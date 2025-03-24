package cn.szhg.videoanalysisweb;//package cn.szhg.videoanalysisweb;
//
//import org.bytedeco.javacpp.avcodec;
//import org.bytedeco.javacv.*;
//
//public class Test {
//
//    public static void main(String[] args) throws Exception {
//        String video1Path = "C:\\Users\\10045\\IdeaProjects\\video-analysis-system-back\\video-analysis-system-back\\video-analysis-web\\src\\main\\resources\\44.mp4"; // 第一个视频路径
//        String video2Path = "C:\\Users\\10045\\IdeaProjects\\video-analysis-system-back\\video-analysis-system-back\\video-analysis-web\\src\\main\\resources\\44.mp4"; // 第二个视频路径
//        String outputVideoPath = "C:\\Users\\10045\\IdeaProjects\\video-analysis-system-back\\video-analysis-system-back\\video-analysis-web\\src\\main\\resources\\output_video.mp4"; // 输出视频路径
//        FFmpegFrameRecorder recorder = null;
//        FrameGrabber grabber1 = null;
//        FrameGrabber grabber2 = null;
//        try {
//            // Step 1: 初始化第一个视频抓取器并设置剪切参数
//            grabber1 = new FFmpegFrameGrabber(video1Path);
//            grabber1.setFormat("mp4");
//            grabber1.start();
//            Frame frame;
//            int startFrame1 = (int) (grabber1.getFrameRate() * 0); // 剪切从第10秒开始
//            int endFrame1 = startFrame1 + (int) (grabber1.getFrameRate() * 10); // 持续20秒
//            skipFrames(grabber1, startFrame1);
//
//            // Step 2: 初始化第二个视频抓取器并设置剪切参数
//            grabber2 = new FFmpegFrameGrabber(video2Path);
//            grabber2.setFormat("mp4");
//            grabber2.start();
//            System.out.println("xxxxxxxxxxxxx");
//            System.out.println(grabber2.getFrameRate());
//            int startFrame2 = (int) (grabber2.getFrameRate() * 0); // 剪切从第5秒开始 4
//            int endFrame2 = startFrame2 + (int) (grabber2.getFrameRate() * 10); // 持续20秒
//            skipFrames(grabber2, startFrame2);
//
//            // Step 3: 初始化输出视频记录器
//            recorder = new FFmpegFrameRecorder(outputVideoPath, grabber1.getImageWidth(), grabber1.getImageHeight(), grabber1.getAudioChannels());
//            recorder.setFormat("mp4");
//            recorder.setFrameRate(grabber1.getFrameRate());
//            recorder.setSampleRate(grabber1.getSampleRate());
//            recorder.setVideoCodec(avcodec.AV_CODEC_ID_H264);
//            recorder.setAudioCodec(avcodec.AV_CODEC_ID_AAC);
//            recorder.start();
//
//            // Step 4: 处理第一个视频片段
//            processVideoSegment(grabber1, recorder, endFrame1 - startFrame1);
//
//            // Step 5: 处理第二个视频片段
//            processVideoSegment(grabber2, recorder, endFrame2 - startFrame2);
//
//            System.out.println("视频处理完成！");
//        } finally {
//            if (recorder != null) {
//                recorder.stop();
//            }
//            if (grabber1 != null) {
//                grabber1.stop();
//            }
//            if (grabber2 != null) {
//                grabber2.stop();
//            }
//        }
//    }
//
//    private static void skipFrames(FrameGrabber grabber, int framesToSkip) throws Exception {
//        for (int i = 0; i < framesToSkip; i++) {
//            grabber.grabFrame();
//        }
//    }
//
//    private static void processVideoSegment(FrameGrabber grabber, FFmpegFrameRecorder recorder, int framesToProcess) throws Exception {
//        Frame frame;
//        for (int i = 0; i < framesToProcess; i++) {
//            frame = grabber.grabFrame();
//            if (frame == null) {
//                break;
//            }
//            recorder.record(frame);
//        }
//    }
//
//}
