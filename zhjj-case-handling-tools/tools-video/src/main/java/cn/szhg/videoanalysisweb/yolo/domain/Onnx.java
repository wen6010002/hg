package cn.szhg.videoanalysisweb.yolo.domain;

import ai.onnxruntime.*;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.szhg.videoanalysisweb.yolo.out.DetectionOutput;
import cn.szhg.videoanalysisweb.yolo.out.Output;
import cn.szhg.videoanalysisweb.utils.ImageUtil;
import cn.szhg.videoanalysisweb.yolo.out.VideoOutput;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.VideoCapture;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * onnx抽象类，没写get 和 set 自己增加
 */
@Slf4j
@Data
public abstract class Onnx {
//    static {
//        // 加载 OpenCV 的本地库
////        System.loadLibrary("opencv_java470");
//        System.load("C:\\Users\\10045\\IdeaProjects\\szhg-zhjj3\\opencv_java430.dll");
//        System.load("C:\\Users\\10045\\IdeaProjects\\szhg-zhjj3\\opencv_videoio_ffmpeg430_64.dll");
    /// /        Core.setErrorVerbosity(false); // 设置日志级别为DEBUG，数值越低日志越详细
//    }


    protected OrtEnvironment environment;//ONNX Runtime的环境对象，用于管理会话（Session）和资源。它是创建模型会话的必要基础对象。

    protected OrtSession session;//ONNX模型的会话对象，负责执行模型推理。通过environment和模型路径创建，支持配置GPU或CPU执行。

    protected String[] labels;//模型分类标签的数组，每个元素对应一个类别名称（如“person”、“car”等），用于在检测结果中显示类别名称。

    protected double[][] colors;//每个标签对应的颜色数组，每个颜色由RGB三个分量表示。例如，colors[i]对应第i个标签的颜色，用于绘制边界框。

    boolean gpu = false;//标志是否使用GPU进行推理。如果为true，则在创建会话时启用CUDA（需GPU支持）

    long[] input_shape = {1, 3, 640, 640};//模型输入张量的形状，表示模型期望的输入格式：
    //1：批量大小（batch size）
    //3：通道数（RGB图像）。
    //640x640：输入图像的宽度和高度。模型要求输入图像必须调整为此尺寸。

    int stride = 32;
    //模型的步幅（stride），通常用于目标检测模型（如YOLO）中，表示特征图与输入图像的像素对应关系。

    public float confThreshold = 0.45F;
    //置信度阈值（confidence threshold），用于过滤置信度低于此值的检测结果。只有置信度≥0.45的预测框会被保留

    public OnnxJavaType inputType;
    //输入张量的数据类型（如FLOAT或UINT8），从模型元数据中获取，用于预处理时正确转换输入数据。

    OnnxTensor inputTensor;
    //预处理后的输入张量，准备传入模型进行推理。其数据类型和形状由inputType和input_shape决定。

    public float nmsThreshold = 0.45F;
    //非极大值抑制（NMS）阈值，用于去除重叠的检测框。若两个框的IoU（交并比）超过此阈值，则保留置信度高的框。

    public double ratio;//图像缩放比例，由letterbox方法计算。表示原始图像缩放到模型输入尺寸时的缩放因子。
    public double dw;//图像缩放后在宽度方向上的填充量（左右填充的平均值）。用于后续将检测框坐标还原到原始图像的尺寸。
    public double dh;//图像缩放后在高度方向上的填充量（上下填充的平均值）。与dw一起用于坐标转换。


    /**
     * 初始化
     *
     * @param labels     模型分类标签
     * @param model_path 模型路径
     * @param gpu        是否开启gou
     * @throws OrtException
     */
    /*Onnx类通过OrtEnvironment和OrtSession初始化模型，
    并从模型的输入信息中获取张量（Tensor）的类型（如UINT8或FLOAT）。
    同时，为每个分类标签随机生成一个颜色，用于绘制检测框。*/
    public Onnx(String[] labels, String model_path, boolean gpu) throws OrtException {
        log.info("模型文件到临时路径:{}", model_path);
        nu.pattern.OpenCV.loadLocally();
        this.labels = labels;
        this.gpu = gpu;
        environment = OrtEnvironment.getEnvironment();
        OrtSession.SessionOptions sessionOptions = new OrtSession.SessionOptions();
        if (gpu) {
            sessionOptions.addCUDA(0);
        }
        session = environment.createSession(model_path, sessionOptions);
        Map<String, NodeInfo> inputMetaMap = session.getInputInfo();
        NodeInfo inputMeta = inputMetaMap.get(session.getInputNames().iterator().next());//获取第一个输入节点的名称（假设模型只有一个输入）
        this.inputType = ((TensorInfo) inputMeta.getInfo()).type;
        System.out.println(inputMeta.toString());


        colors = new double[labels.length][3];//RGB
        for (int i = 0; i < colors.length; i++) {
            Random random = new Random();
            double[] color = {random.nextDouble() * 256, random.nextDouble() * 256, random.nextDouble() * 256};
            colors[i] = color;
        }
    }


    public List<Output> processimg(Mat img, Mat image) throws OrtException {

        //letterbox方法,对图像预处理
        int[] shape = {img.rows(), img.cols()};

        double r = Math.min((double) input_shape[2] / shape[0], (double) input_shape[3] / shape[1]);

        Size newUnpad = new Size(Math.round(shape[1] * r), Math.round(shape[0] * r));
        double dw = (double) input_shape[2] - newUnpad.width, dh = (double) input_shape[3] - newUnpad.height;

        dw /= 2;
        dh /= 2;

        if (shape[1] != newUnpad.width || shape[0] != newUnpad.height) {
            Imgproc.resize(img, img, newUnpad, 0, 0, Imgproc.INTER_LINEAR);
        }
        int top = (int) Math.round(dh - 0.1), bottom = (int) Math.round(dh + 0.1);
        int left = (int) Math.round(dw - 0.1), right = (int) Math.round(dw + 0.1);

        Core.copyMakeBorder(img, img, top, bottom, left, right, Core.BORDER_CONSTANT, new Scalar(new double[]{114, 114, 114}));
        this.ratio = r;
        this.dh = dh;
        this.dw = dw;


        //preprocess方法，对图像进行识别
        //图像缩放和填充
        Imgproc.cvtColor(img, img, Imgproc.COLOR_BGR2RGB);
        Map<String, OnnxTensor> container = new HashMap<>();//准备一个键值对容器，用于存储模型输入张量。

        if (this.inputType.equals(OnnxJavaType.UINT8)) {
            byte[] whc = new byte[(int) (input_shape[0] * input_shape[1] * input_shape[2] * input_shape[3])];
            img.get(0, 0, whc);
            byte[] chw = ImageUtil.whc2cwh(whc);
            ByteBuffer inputBuffer = ByteBuffer.wrap(chw);
            inputTensor = OnnxTensor.createTensor(this.environment, inputBuffer, input_shape, this.inputType);
        } else {

            img.convertTo(img, CvType.CV_32FC1, 1. / 255);
            float[] whc = new float[(int) (input_shape[0] * input_shape[1] * input_shape[2] * input_shape[3])];
            img.get(0, 0, whc);
            float[] chw = ImageUtil.whc2cwh(whc);
            FloatBuffer inputBuffer = FloatBuffer.wrap(chw);
            inputTensor = OnnxTensor.createTensor(this.environment, inputBuffer, input_shape);
        }
        container.put(this.session.getInputInfo().keySet().iterator().next(), inputTensor);

        return this.postprocess(this.session.run(container), img);
    }

    public String saveFrame(Mat image, List<Output> result, String outputDir) {
        //drawprocess,根据处理的结果对图像进行保存
        for (Output output : result) {
            System.err.println(output.toString());
            Point topLeft = new Point(output.getLocation().get(0).get("x"), output.getLocation().get(0).get("y"));
            Point bottomRight = new Point(output.getLocation().get(2).get("x"), output.getLocation().get(2).get("y"));

            Scalar color = new Scalar(colors[output.getClsId()]);

            Imgproc.rectangle(image, topLeft, bottomRight, color, 2);

            Point boxNameLoc = new Point(output.getLocation().get(0).get("x"), output.getLocation().get(0).get("y"));

            // 也可以二次往视频画面上叠加其他文字或者数据，比如物联网设备数据等等
            Imgproc.putText(image, labels[output.getClsId()], boxNameLoc, Imgproc.CV_CHAIN_CODE, 0.7, color, 2);
        }
        // 检查目录是否存在，如果不存在则创建
        File directory = new File(outputDir);
        FileUtil.mkdir(directory);
        // 设置保存文件的完整路径
        String filename = IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "jpg";
        File outFile = new File(outputDir, filename);
        String outputPath = outFile.getAbsolutePath();
        // 保存图像
        Imgcodecs.imwrite(outputPath, image);
        System.err.println("----------------------推理成功的图像保存在项目的video目录下：" + outputPath + "，可以打开查看效果！---------------------------------");

        return outputPath;
    }

    /**
     * 后处理
     *
     * @param result
     * @return
     * @throws OrtException
     */
    public abstract List<Output> postprocess(OrtSession.Result result, Mat img) throws OrtException;


    /**
     * 处理视频
     *
     * @param videoPath
     * @param frameInterval
     * @throws RuntimeException
     * @throws OrtException
     */
    public List<VideoOutput> readVideo(String videoPath, int frameInterval, int frameRate, String outputDir) throws RuntimeException, OrtException {
        VideoCapture capture = new VideoCapture(videoPath);
        if (!capture.isOpened()) {
            System.out.println();
            throw new RuntimeException("无法打开视频文件：" + videoPath);
        }

        // 2. 处理每一帧
        Mat frame = new Mat();
        int frameCount = 0;
        List<VideoOutput> videoOutputList = new ArrayList<>();
        Integer startFrame = null;
        Integer endFrame = null;
        Mat startImage = null;
        Mat endImage = null;
        double startConfidence = 0.0;
        double endConfidence = 0.0;
        List<Output> startOutputs = new ArrayList<>();
        List<Output> endOutputs = new ArrayList<>();
        boolean isContinuousSegment = false; // 标识是否在一个连续片段中
        while (true) {
            if (!capture.read(frame)) break; // 读取下一帧

            // 跳过空帧
            if (frame.empty())
                continue;

            // 仅处理间隔帧
            if (frameCount % frameInterval != 0) {
                frameCount++;
                continue;
            }

            // 执行推理
            System.out.println("正在处理第 " + frameCount + " 帧");
            List<Output> result = processimg(frame.clone(), frame);
            if (!result.isEmpty()) {
                if (startFrame == null) { // 开始一个新的视频片段
                    startFrame = frameCount;
                    startImage = frame.clone();
                    startConfidence = result.get(0).getConfidence();
                    startOutputs = new ArrayList<>(result);
                    isContinuousSegment = true;
                }
                endFrame = frameCount;
                endImage = frame.clone();
                endOutputs = new ArrayList<>(result);
                endConfidence = result.get(0).getConfidence();
            } else {
                if (isContinuousSegment && startFrame != null) { // 结束当前视频片段

                    //保存开始帧
                    String startFrameUrl = saveFrame(startImage, startOutputs, outputDir);
                    String endFrameUrl = saveFrame(endImage, endOutputs, outputDir);

                    VideoOutput videoOutput = new VideoOutput();
                    videoOutput.setStartFrame(startFrame);
                    videoOutput.setEndFrame(endFrame);
                    videoOutput.setStartFrameUrl(startFrameUrl);
                    videoOutput.setEndFrameUrl(endFrameUrl);
                    videoOutputList.add(videoOutput);
                    videoOutput.setConfidence(Math.max(startConfidence, endConfidence));
                    startFrame = null;
                    endFrame = null;
                    isContinuousSegment = false;
                    startConfidence = endConfidence = 0.0;
                }
            }

            frameCount++;
        }
        // 处理循环结束后可能存在的最后一个片段
        if (isContinuousSegment && startFrame != null) {
            //保存开始帧
            String startFrameUrl = saveFrame(startImage, startOutputs, outputDir);
            String endFrameUrl = saveFrame(endImage, endOutputs, outputDir);
            VideoOutput videoOutput = new VideoOutput();
            videoOutput.setStartFrame(startFrame);
            videoOutput.setEndFrame(endFrame);
            videoOutput.setStartFrameUrl(startFrameUrl);
            videoOutput.setEndFrameUrl(endFrameUrl);
            videoOutputList.add(videoOutput);
            videoOutput.setConfidence(Math.max(startConfidence, endConfidence));
        }


        return mergerVideo(videoOutputList, frameRate, 3);
    }


    private List<VideoOutput> mergerVideo(List<VideoOutput> videoOutputList, int frameRate, int mergerSecond) {
        List<VideoOutput> merger = new ArrayList<>();
        for (int i = 0; i < videoOutputList.size(); i++) {
            VideoOutput videoOutput = videoOutputList.get(i);
            if (i == 0) {
                merger.add(videoOutput);
            } else {
                VideoOutput lastVideoOutput = merger.get(merger.size() - 1);
                if ((videoOutput.getStartFrame() - lastVideoOutput.getEndFrame()) / frameRate <= mergerSecond) {
                    // 合并两个视频片段
                    lastVideoOutput.setEndFrame(videoOutput.getEndFrame());
                    lastVideoOutput.setEndFrameUrl(videoOutput.getEndFrameUrl());
                } else {
                    merger.add(videoOutput);
                }
            }
        }
        return merger;
    }
}