package cn.szhg.videoanalysisweb.utils;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.IdUtil;
import cn.szhg.videoanalysisweb.constant.CommonConstants;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateTimeValidator {

    // 定义时间格式
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN);
    private static final String DATE_PATTERN = "^\\d{4}-(0[1-9]|1[012])-(0[1-9]|[12]\\d|3[01])$";
    private static  final String TIME_PATTERN = "^\\d{2}:\\d{2}:\\d{2}$";

    public static boolean isValidDateTime(String dateTime) {
        if (dateTime == null) {
            return false;
        }
        dateFormat.setLenient(false); // 设置为非宽松模式，严格匹配格式
        try {
            // 尝试解析字符串
            dateFormat.parse(dateTime);
            return true;
        } catch (ParseException e) {
            // 解析失败，返回false
            return false;
        }
    }




    public static String StringDateAdd(String updateDateTime,String addTime) {
        // 定义日期时间格式化器
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter durationFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        // 解析日期时间字符串为 LocalDateTime 对象
        LocalDateTime dateTime = LocalDateTime.parse(updateDateTime, dateTimeFormatter);

        // 解析时间间隔字符串为 Duration 对象
        // 先将其转换为秒数
        String[] parts = addTime.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        int seconds = Integer.parseInt(parts[2]);
        Duration duration = Duration.ofHours(hours).plusMinutes(minutes).plusSeconds(seconds);

        // 将日期时间加上时间间隔
        LocalDateTime resultDateTime = dateTime.plusSeconds(duration.getSeconds());
        return resultDateTime.format(dateTimeFormatter);
    }



    /**
     * @param updateTime 需要修改的时间 格式为 HH:mm:ss
     * @param addTime 需要往前后往后的秒数 负数往前加 正数往后加
     * @return HH:mm:ss
     */
    public static String StringTimeAdd(String updateTime,int addTime) {

        // 定义时间格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");


        // 解析时间字符串为 LocalTime 对象
        LocalTime time = LocalTime.parse(updateTime, formatter);

        // 创建一个持续时间为一秒的 Duration 对象
        Duration duration = Duration.ofSeconds(addTime);

        // 将时间往前移动一秒
        LocalTime adjustedTime = time.minus(duration);

        // 格式化调整后的时间并输出
        return adjustedTime.format(formatter);
    }



    /**
     * 将时间字符串（格式为 "HH:mm:ss", "mm:ss", 或 "ss"）转换为总秒数。
     *
     * @param timeStr 时间字符串，例如 "00:13:08", "13:08", 或 "08"
     * @return 总秒数
     */
    public static int convertToSeconds(String timeStr) {
        String[] parts = timeStr.split(":");

        int totalSeconds = 0;

        switch (parts.length) {
            case 3: // "HH:mm:ss"
                totalSeconds += Integer.parseInt(parts[0]) * 3600; // 小时转秒
            case 2: // "mm:ss" 或 "HH:mm:ss"
                totalSeconds += Integer.parseInt(parts[parts.length - 2]) * 60; // 分钟转秒
            case 1: // "ss" 或 "mm:ss" 或 "HH:mm:ss"
                totalSeconds += Integer.parseInt(parts[parts.length - 1]); // 秒
                break;
            default:
                throw new IllegalArgumentException("时间字符串格式不正确，应为 'HH:mm:ss', 'mm:ss' 或 'ss'");
        }
        return totalSeconds;
    }


    public static String secondsConvertToTime(int seconds) {
        LocalTime time = LocalTime.of(0,0,0).plusSeconds(seconds);
        return time.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }





    public static void main(String[] args) throws Exception {
        // 緩存开始时间和结束时间兩幀图片的路径
        // 根据路径生成唯一的文件名
        String startImageUrl = "C:\\Users\\10045\\Desktop\\new\\" + CommonConstants.URL_SEPARATOR + IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "jpg";
        // 将秒数转换为帧数
        int startFrameNum = DateTimeValidator.convertToSeconds("00:19:00") * (int) Double.parseDouble("30.0");
        System.out.println(startFrameNum);
        // 获取视频当前时间图像
        VideoUtils.fetchFrameByNumber("C:\\Users\\10045\\Desktop\\new\\2月28日.mp4", startImageUrl, startFrameNum);
        String[] startSplit = startImageUrl.split("/");
        Integer startSplitLen = startSplit.length - 1;
        String startPath = "http://127.0.0.1:9091/download/images/" + startSplit[startSplitLen];
        System.out.println(startPath);
    }

}