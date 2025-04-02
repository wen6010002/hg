package cn.szhg.videoanalysisweb;

import ai.onnxruntime.OrtException;
import cn.szhg.videoanalysisweb.yolo.YoloV8;
import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Main {

    static String model_path = "/home/lichong/IdeaProjects/szhg-zhjj/zhjj-case-handling-tools/tools-video/src/main/resources/model/stamp2.onnx";
//    static String model_path = "C:\\Users\\10045\\IdeaProjects\\szhg-zhjj3\\zhjj-case-handling-tools\\tools-video\\src\\main\\resources\\model\\stamp2.onnx";

   static String test_img = "/home/lichong/Pictures/2024-09-08 16-44-52 的屏幕截图.png";
   static String test_video = "/home/lichong/Videos/44.mp4";

    static String[] names = {
            "stamp", "other", "car", "motorcycle", "airplane", "bus", "train",
            "truck", "boat", "traffic light", "fire hydrant", "stop sign", "parking meter",
            "bench", "bird", "cat", "dog", "horse", "sheep", "cow", "elephant", "bear",
            "zebra", "giraffe", "backpack", "umbrella", "handbag", "tie", "suitcase",
            "frisbee", "skis", "snowboard", "sports ball", "kite", "baseball bat",
            "baseball glove", "skateboard", "surfboard", "tennis racket", "bottle",
            "wine glass", "cup", "fork", "knife", "spoon", "bowl", "banana", "apple",
            "sandwich", "orange", "broccoli", "carrot", "hot dog", "pizza", "donut",
            "cake", "chair", "couch", "potted plant", "bed", "dining table", "toilet",
            "tv", "laptop", "mouse", "remote", "keyboard", "cell phone", "microwave",
            "oven", "toaster", "sink", "refrigerator", "book", "clock", "vase", "scissors",
            "teddy bear", "hair drier", "toothbrush"};

    private static String copyModelToTempFile(String modelFileName) throws Exception {
        ClassLoader classLoader = Main.class.getClassLoader();
        try (InputStream inputStream = classLoader.getResourceAsStream(modelFileName)) {
            if (inputStream == null) {
                throw new IllegalStateException("模型文件未找到: " + modelFileName);
            }

            Path tempFile = Files.createTempFile("onnx-model", ".onnx");
            Files.copy(inputStream, tempFile, StandardCopyOption.REPLACE_EXISTING);
            return tempFile.toString();
        }
    }
    public static void main(String[] args) throws Exception {
        // 1. 初始化模型
        // 全局new一次即可，千万不要每次使用都new。可以使用@Bean，或者在spring项目启动时初始化一次即可
        Onnx onnx = new YoloV8(names,copyModelToTempFile("model/stamp2.onnx"),false);
        //Onnx onnx = new YoloV7(names,model_path,false);
        //Onnx onnx = new YoloV5(labels,model_path,false);
        System.out.println(Core.getBuildInformation());
        // 2. 读取图像
        // 也可以使用接口收到的base64图像Imgcodecs.imdecode()
        Mat img = Imgcodecs.imread(test_img);
//        onnx.processimg(img,img);
        onnx.readVideo(test_video,20);
    }


}




