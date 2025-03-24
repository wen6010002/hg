package cn.szhg.videoanalysisweb.utils;


//通过java代码调用c++代码，实现模型推理，通过回调函数将模型推理的结果传递给java代码
public class LM {

    static {
        System.loadLibrary("callLMImpl");
    }


//    public static void main(String[] args){
//        String path="/home/lichong/Videos/3.mp4";
//        String framerate="60";
//        LM mylm=new LM();
//        String s = mylm.callOCR(path, framerate);
//        System.out.println("接收到返回的字符串："+s);
//
//
//        String[] plates=s.split(";");
//        System.out.println("车牌数："+plates.length);
//
//
//        for (String plate : plates) {
//
//            System.out.println(plate);smi
//            String[] info=plate.split(",");
//
//            System.out.println("信息数量："+info.length);
//            System.out.println("start_frame, end_frame, plate, location, start_time, end_time, confidence, color, label\n" +
//                    ", point1_x, point1_y, point2_x, point2_y, point3_x, point3_y,point4_x, point4_y 依次是：");
//            for (int i = 0; i < info.length; i++) {
//                System.out.println("第"+i+"个信息："+info[i]);
//            }
//
//        }
//
//        System.out.println("结束运行！");
//    }

//    public static void main(String[] args){
//        String path="/home/lichong/Videos/3.mp4";
//        String[] dateLoc=new String[]{"0.02","0.03","0.21","0.1"};
//        String[] timeLoc=new String[]{"0.36","0.03","0.18","0.1"};
//        String[] coordLoc=new String[]{"0","0.9","0.92","0.10"};
//        LM mylm = new LM();
//        for(int frame=0;frame<50;frame++) {
//            String frameStr=String.valueOf(frame);
//            String s = mylm.analysisVideo(path, frameStr, dateLoc, timeLoc,coordLoc);
//            System.out.println("接收到返回的字符串：" + s);
//        }
//    }

//    public static void main(String[] args){
//        String path="/home/lichong/Videos/3.mp4";
//        String[] dateLoc=new String[]{"0.02","0.03","0.21","0.1"};
//        String[] timeLoc=new String[]{"0.36","0.03","0.18","0.1"};
//        String[] coordLoc=new String[]{"0","0.9","0.92","0.10"};
//        LM mylm = new LM();
//        for(int frame=0;frame<50;frame++) {
//            String frameStr=String.valueOf(frame);
//            String s = mylm.analysisVideo(path, frameStr, dateLoc, timeLoc,coordLoc);
//            System.out.println("接收到返回的字符串：" + s);
//        }
//    }

    public static void main(String[] args) {
//        String path = "/home/lichong/Videos/43.mp4";
//        LM mylm = new LM();
//        String[] dateLoc=new String[]{"0.02","0.03","0.21","0.1"};
//        String[] timeLoc=new String[]{"0.36","0.03","0.18","0.1"};
//        String[] coordLoc=new String[]{"0","0.9","0.92","0.10"};
//
//        for(int frame=0; frame<10000;frame++) {
//            String frameStr = String.valueOf(frame);
//
//            String date= mylm.analysisText(path,frameStr,dateLoc);
//            String time= mylm.analysisText(path,frameStr,timeLoc);
//            String coord= mylm.analysisText(path,frameStr,coordLoc);
//            String plate=mylm.analysisPlate(path,frameStr);
//            System.out.println("======================Result=======================");
//            System.out.println("date:"+date+" "+time+" local"+coord);
//            System.out.println("plate,confidence, color, label, point1_x, point1_y, point2_x, point2_y, point3_x, point3_y,point4_x, point4_y 依次是：");
//            System.out.println(plate);
//
//        }
//        String s = mylm.callOCR(path, "30");
//        System.out.println(s);
//        LM.testAnalysisPlate();
        LM.testSnalysisTimeAndLocation();

        LM.testSnalysisVideo();
    }

    public static void testSnalysisTimeAndLocation() {
        String path = "/home/lichong/Videos/3.mp4";
        LM mylm = new LM();
        String[] dateLoc = new String[]{"0.02", "0.03", "0.21", "0.1"};
        String[] timeLoc = new String[]{"0.36", "0.03", "0.18", "0.1"};
        String[] coordLoc = new String[]{"0", "0.9", "0.92", "0.10"};
        String result = mylm.analysisTimeAndLocation(path, "25",dateLoc,timeLoc,coordLoc);
        System.out.println("\n帧数，时间，地点：");
        System.out.println(result);

        System.out.println("结束运行！");
    }

    public static void testSnalysisVideo() {
        String path = "/home/lichong/Videos/3.mp4";
        String[] dateLoc = new String[]{"0.02", "0.03", "0.21", "0.1"};
        String[] timeLoc = new String[]{"0.36", "0.03", "0.18", "0.1"};
        String[] coordLoc = new String[]{"0", "0.9", "0.92", "0.10"};
        LM mylm = new LM();
        for (int frame = 0; frame < 50; frame++) {
            String frameStr = String.valueOf(frame);
            String s = mylm.analysisVideo(path, frameStr, dateLoc, timeLoc, coordLoc);
            System.out.println("接收到返回的字符串：" + s);
        }
    }

    public static void testAnalysisPlate() {
        String path = "/home/lichong/Videos/43.mp4";
        LM mylm = new LM();
        String plateResult = mylm.analysisPlate(path, "25");
        String[] plates = plateResult.split(";");
        System.out.println("车牌数：" + plates.length);


        for (String plate : plates) {

            String[] info = plate.split(",");

            System.out.println("信息数量：" + info.length);
            System.out.println("start_frame, end_frame, plate,confidence, color, label, point1_x, point1_y, point2_x, point2_y, point3_x, point3_y,point4_x, point4_y 依次是：");
//            for (int i = 0; i < info.length; i++) {
//                System.out.println("第"+i+"个信息："+info[i]);
//            }

            System.out.println(plate);

        }


        System.out.println("结束运行！");
    }

    public native String callOCR(String str1, String str2,String[] dateLoc, String[] timeLoc, String[] coordLoc);

    public native String analysisVideo(String path, String frame, String[] dateLoc, String[] timeLoc, String[] coordLoc);

    /**
     * 文本识别
     *
     * @return
     */
    public native String analysisText(String path, String frame, String[] dataLoc);

    /**
     * 车牌识别
     */
    public native String analysisPlate(String path, String skipFrame);


    public native String analysisTimeAndLocation(String path, String skipFrame, String[] dateLoc, String[] timeLoc, String[] coordLoc);


}
