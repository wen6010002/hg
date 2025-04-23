package cn.szhg.videoanalysisweb;

import ai.onnxruntime.OrtException;
import cn.szhg.videoanalysisweb.videoHandler.FFmpegWrapper;
import cn.szhg.videoanalysisweb.yolo.YoloV8;
import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import cn.szhg.videoanalysisweb.yolo.out.VideoOutput;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;

import java.util.List;

public class Main {

//    static String model_path = "./dp/src/main/resources/model/stamp2.onnx";
    static String model_path = "C:\\Users\\10045\\IdeaProjects\\szhg-zhjj3\\zhjj-case-handling-tools\\tools-video\\src\\main\\resources\\model\\stamp2.onnx";

   static String test_img = "C:\\Users\\10045\\IdeaProjects\\szhg-zhjj3\\dp\\images\\20250313222608.png";
   static String test_video = "C:\\Users\\10045\\IdeaProjects\\szhg-zhjj3\\dp\\images\\1.mp4";

    static String[] names = {
            "yes", "no"};

    public static void main(String[] args) throws OrtException {
//        // 1. 初始化模型
//        // 全局new一次即可，千万不要每次使用都new。可以使用@Bean，或者在spring项目启动时初始化一次即可
//        Onnx onnx = new YoloV8(names,model_path,false,"./dp/video");
//        //Onnx onnx = new YoloV7(names,model_path,false);
//        //Onnx onnx = new YoloV5(labels,model_path,false);
//        System.out.println(Core.getBuildInformation());
//        // 2. 读取图像
//        // 也可以使用接口收到的base64图像Imgcodecs.imdecode()
////        Mat image = Imgcodecs.imread(test_img);
////        onnx.processimg(image.clone(),image);
//        List<VideoOutput> outputs= onnx.readVideo(test_video,20);
//        System.out.println(outputs);


        FFmpegWrapper.executeFfmpeg("C:\\Users\\10045\\ff\\ffmpeg-7.0.2-essentials_build\\ffmpeg-7.0.2-essentials_build\\bin\\ffmpeg.exe","C:\\Users\\10045\\Desktop\\new\\布吉综合业务科_20241219-4.264","C:\\Users\\10045\\Desktop\\new\\out.mp4");
    }


}




