package cn.szhg.videoanalysisweb.utils;

import cn.hutool.core.util.IdUtil;
import cn.szhg.videoanalysisweb.domain.constant.CommonConstants;
import cn.szhg.videoanalysisweb.utils.video.VideoUtils;

public class CharUtil {
    /**
     * 去除字符串中的所有中文字符
     *
     * @param input 输入的字符串
     * @return 去除中文后的字符串
     */
    public static String removeChineseCharacters(String input) {
        if (input == null) {
            return null;
        }
        // 正则表达式匹配中文字符（包括全角标点符号）
        return input.replaceAll("[\\u4e00-\\u9fa5]", "");
    }
    public static void main(String[] args) throws Exception {
        // 緩存开始时间和结束时间兩幀图片的路径
        // 根据路径生成唯一的文件名
        String startImageUrl = "C:\\Users\\10045\\Desktop\\new\\" + CommonConstants.URL_SEPARATOR + IdUtil.simpleUUID() + cn.hutool.core.util.CharUtil.DOT + "jpg";
        // 将秒数转换为帧数
        int startFrameNum = DateTimeValidator.convertToSeconds("00:18:00") * (int) Double.parseDouble("30.0");
        System.out.println(startFrameNum);
        // 获取视频当前时间图像
        VideoUtils.fetchFrameByNumber("C:\\Users\\10045\\Desktop\\new\\2月28日.mp4", startImageUrl, 31000);
        String[] startSplit = startImageUrl.split("/");
        Integer startSplitLen = startSplit.length - 1;
        String startPath = "http://127.0.0.1:9091/download/images/" + startSplit[startSplitLen];
        System.out.println(startPath);
    }
}
