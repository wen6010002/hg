package cn.szhg.videoanalysisweb.yolo;

import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtSession;

import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import cn.szhg.videoanalysisweb.yolo.out.DetectionOutput;
import cn.szhg.videoanalysisweb.yolo.out.Output;
import cn.szhg.videoanalysisweb.utils.ImageUtil;
import org.opencv.core.Mat;

import java.util.*;

public class YoloV8 extends Onnx {
    /**
     * 初始化
     *
     * @param labels     模型分类标签
     * @param model_path 模型路径
     * @param gpu        是否开启gou
     * @throws OrtException
     */
    public YoloV8(String[] labels, String model_path, boolean gpu) throws OrtException {
        super(labels, model_path, gpu);
    }

    @Override
    public List<Output> postprocess(OrtSession.Result result, Mat img) throws OrtException {
        float[][] outputData = ((float[][][])result.get(0).getValue())[0];
        outputData = ImageUtil.transposeMatrix(outputData);
        //int targetClassId=0;
        Map<Integer, List<float[]>> class2Bbox = new HashMap<>();
        //List<float[]> filteredBboxes = new ArrayList<>();
        for (float[] bbox : outputData) {
            // 提取类别概率
            float[] conditionalProbabilities = Arrays.copyOfRange(bbox, 4, outputData.length);
            int label = ImageUtil.argmax(conditionalProbabilities);// 获取置信度最高的类别
            float conf = conditionalProbabilities[label];

            if (conf < confThreshold) continue;// 过滤低置信度

            // 更新置信度到bbox数组的第4位
            bbox[4] = conf;

            // 将边界框从中心点宽高（xywh）转为左上右下坐标（xyxy）
            ImageUtil.xywh2xyxy(bbox);

            // 检查坐标是否合法（防止无效框）
            if (bbox[0] >= bbox[2] || bbox[1] >= bbox[3]) continue;

             //按类别存储边界框
            class2Bbox.putIfAbsent(label, new ArrayList<>());
            class2Bbox.get(label).add(bbox);
            if(label==0){
                System.out.println("检测到stamp，置信度：" + conf);
            }
        }
       List<Output>  outputList = new ArrayList<>();
        for (Map.Entry<Integer, List<float[]>> entry : class2Bbox.entrySet()) {
            List<float[]> bboxes = entry.getValue();
            bboxes = ImageUtil.nonMaxSuppression(bboxes, this.nmsThreshold);
            for (float[] x : bboxes) { //预处理进行了缩放，后处理要放大回来

                double x0 = (x[0] - this.dw) / this.ratio;

                double y0 = (x[1] - this.dh) / this.ratio;

                double x1 = (x[2] - this.dw) / this.ratio;
               double y1 = (x[3] - this.dh) / this.ratio;

                Output output = new DetectionOutput(1,(int)x0,(int)y0,(int)x1,(int)y1,entry.getKey(),x[4], labels[entry.getKey()]);
               outputList.add(output);
            }
        }
        return outputList;

    }


}
