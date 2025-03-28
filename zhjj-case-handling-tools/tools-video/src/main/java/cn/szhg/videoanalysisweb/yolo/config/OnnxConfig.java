package cn.szhg.videoanalysisweb.yolo.config;


import ai.onnxruntime.OrtException;
import cn.szhg.videoanalysisweb.yolo.YoloV8;
import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import jakarta.annotation.PostConstruct;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Configuration
public class OnnxConfig {
    //static String yolov8_model_path = "C:\\Users\\10045\\IdeaProjects\\szhg-zhjj3\\zhjj-case-handling-tools\\tools-video\\src\\main\\resources\\model\\stamp2.onnx";
//    static String yolov8_model_path = "/home/lichong/IdeaProjects/szhg-zhjj/zhjj-case-handling-tools/tools-video/src/main/resources/model/stamp2.onnx";


    static String[] names = {"person", "bicycle"};


    // 复制模型文件到临时文件以便加载
    private String copyModelToTempFile(String modelFileName) throws Exception {
        ClassLoader classLoader = getClass().getClassLoader();
        try (InputStream inputStream = classLoader.getResourceAsStream(modelFileName)) {
            if (inputStream == null) {
                throw new IllegalStateException("模型文件未找到: " + modelFileName);
            }

            Path tempFile = Files.createTempFile("onnx-model", ".onnx");
            Files.copy(inputStream, tempFile, StandardCopyOption.REPLACE_EXISTING);
            return tempFile.toString();
        }
    }



    @Bean(name = "YoloV8Onnx")
    public Onnx YoloV8Onnx() throws Exception {
        // 加载模型(按需求修改需要加载的模型)
        String modelPath = copyModelToTempFile("model/stamp2.onnx");
        return new YoloV8(names, modelPath, false);
    }



}
