//package cn.szhg.tduck.handle;
//
//import cn.hutool.core.util.ObjectUtil;
//
//import cn.szhg.tduck.treasure.constants.TreasureLicenseConstants;
//import org.jetbrains.annotations.NotNull;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Random;
//import java.util.UUID;
//
///**
// * Base64加解密算法
// * </p>
// * Base64加密算法：<br/>
// * 1、获取字符串中每个字符的ASCII码；<br/>
// * 2、按照每3个8bit的字符为一组来分组，即每组24bit；<br/>
// * 3、将这24bit划分成4个6bit的4个单位，每个单位前面添加2个0，得到4个8bit的单位；<br/>
// * 4、将每个8bit的单位转换成十进制数字，对照Base64编码表找到对应的字符进行拼接，得到最终的加密后的字符串。<br/>
// * </p>
// * Base64解密算法：<br/>
// * 1、读入4个字符，对照Base64编码表找到字符对应的索引，生成4个6为的值；<br/>
// * 2、将这4个6为的值拼接起来，形成一个24为的值；<br/>
// * 3、将这个24位的值按照8位一组截断成3个8位的值；<br/>
// * 4、对照ASCII表找到这三个8位的值对应的字符，即解码后的字符。<br/>
// * </p>
// * 注意事项：<br/>
// * 1、被编码的字符必须是8bit的，即必须在ASCII码范围内，中文不行；<br/>
// * 2、如果被编码的字符长度不是3的倍数，则在最后添加1或2个0，对应的输出字符为“=”；
// * 3、给定一个字符串，用Base64方法对其进行加密后解密，得到的结果就不是开始时候的字符串了。<br/>
// * @author ZHIMENG
// */
//public class Base64Utils {
//    private static final Map<Integer, Character> BASE64_CHAR_MAP = new HashMap<>();
//    private static final String BASE64_CHAR_STRING = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
//
//    private static volatile Base64Utils instance;
//
//    private Base64Utils() {
//        for (int i = 0; i < BASE64_CHAR_STRING.length(); i++) {
//            char c = BASE64_CHAR_STRING.charAt(i);
//            BASE64_CHAR_MAP.put(i, c);
//        }
//    }
//
//    public static Base64Utils getInstance() {
//        if (ObjectUtil.isNull(instance)) {
//            synchronized (Base64Utils.class) {
//                if (ObjectUtil.isNull(instance)) {
//                    instance = new Base64Utils();
//                }
//            }
//        }
//        return instance;
//    }
//
//
//    public String addDigitToEachChar(String str, int digit) {
//        StringBuilder sb = new StringBuilder();
//        for (char c : str.toCharArray()) {
//            if (c >= '0' && c <= '9') {
//                int newCharValue = (c - '0' + digit) % 10 + '0';
//                sb.append((char) newCharValue);
//            } else {
//                // 如果原始字符是字母，则直接加上 4，然后转换为对应的字母
//                sb.append((char) ((c - 'A' + digit) % 26 + 'A'));
//            }
//        }
//        return sb.toString();
//    }
//
//    public static void main(String[] args) {
////        String res = "I am the text to be encoded and decoded.";
//        Random random = new Random();
//        String res = random.nextInt(10) + "U20240324";
//
////        String res = "SYS20240420";
//        System.out.println("-------------------------BASE64--------------------------");
//        String base64EncodedStr = Base64Utils.getInstance().encode(res);
//        System.out.println("加密：" + base64EncodedStr);
//        System.out.println("加密.length()=" + base64EncodedStr.length());
//        System.out.println("解密：" + Base64Utils.getInstance().decode(base64EncodedStr));
//        System.out.println("解密：" + Base64Utils.getInstance().decode("NlU4NjgwNjA3MA==72c6"));
//        System.out.println("--------------------");
//        res = random.nextInt(10) + "U20240403";
//        base64EncodedStr = Base64Utils.getInstance().encode(res);
//        System.out.println("加密：" + base64EncodedStr);
//        System.out.println("加密.length()=" + base64EncodedStr.length());
//        System.out.println("解密：" + Base64Utils.getInstance().decode(base64EncodedStr));
//    }
//
//    private static @NotNull StringBuilder getBinaryStringBuilder(String origin) {
//        StringBuilder binaryString = new StringBuilder();
//        // convert base64 string to binary string
//        for (int i = 0; i < origin.length(); i++) {
//            char c = origin.charAt(i);
//            int ascii = BASE64_CHAR_STRING.indexOf(c);
//            StringBuilder binaryCharString = new StringBuilder(Integer.toBinaryString(ascii));
//            while (binaryCharString.length() < 6) {
//                binaryCharString.insert(0, "0");
//            }
//            binaryString.append(binaryCharString);
//        }
//        return binaryString;
//    }
//
//    public String subDigitToEachChar(String str, int digit) {
//        StringBuilder sb = new StringBuilder();
//        for (char c : str.toCharArray()) {
//            if (c >= '0' && c <= '9') {
//                int newCharValue = (c - '0' - digit + 10) % 10 + '0';
//                sb.append((char) newCharValue);
//            } else {
//                // 如果原始字符是字母，则直接加上 4，然后转换为对应的字母
//                sb.append((char) ((c - 'A' - digit) % 26 + 'A'));
//            }
//        }
//        return sb.toString();
//    }
//
//    /**
//     * This method is used to encode a normal string to base64 string @param
//     * origin The String to be encoded @return The String after encoded.
//     */
//    public String encode(String origin) {
//        if (origin == null) {
//            return null;
//        }
//        if (origin.isEmpty()) {
//            return "";
//        }
//        int length = origin.length();
//        String originDn = origin;
//        if (origin.contains(TreasureLicenseConstants.AUTH_CHAR)) {
//            String[] split = origin.split(TreasureLicenseConstants.AUTH_CHAR);
//            int digit = Integer.parseInt(split[0]);
//            originDn = split[0] + TreasureLicenseConstants.AUTH_CHAR + addDigitToEachChar(split[1], digit);
//        }
//        StringBuilder binaryString = new StringBuilder();
//        // to binary String
//        for (int i = 0; i < length; i++) {
//            int ascii = originDn.charAt(i);
//            StringBuilder binaryCharString = new StringBuilder(Integer.toBinaryString(ascii));
//            while (binaryCharString.length() < 8) {
//                binaryCharString.insert(0, "0");
//            }
//            binaryString.append(binaryCharString);
//        }
//
//        // to base64 index
//        int beginIndex = 0;
//        int endIndex = beginIndex + 6;
//        StringBuilder base64BinaryString;
//        StringBuilder charString = new StringBuilder();
//        while ((base64BinaryString = new StringBuilder(binaryString.substring(beginIndex, endIndex))).length() > 0) {
//            // if length is less than 6, add "0".
//            while (base64BinaryString.length() < 6) {
//                base64BinaryString.append("0");
//            }
//            int index = Integer.parseInt(base64BinaryString.toString(), 2);
//            char base64Char = BASE64_CHAR_MAP.get(index);
//            charString.append(base64Char);
//            beginIndex += 6;
//            endIndex += 6;
//            if (endIndex >= binaryString.length()) {
//                endIndex = binaryString.length();
//            }
//            if (endIndex < beginIndex) {
//                break;
//            }
//        }
//        if (length % 3 == 2) {
//            charString.append("=");
//        }
//        if (length % 3 == 1) {
//            charString.append("==");
//        }
//        String randomStr = UUID.randomUUID().toString().substring(0, TreasureLicenseConstants.MISLEAD_NUM);
//        return charString.append(randomStr).toString();
//    }
//
//    public String decode(String encodedString) {
//        if (encodedString == null) {
//            return null;
//        }
//        if (encodedString.isEmpty()) {
//            return "";
//        }
//        System.out.println("encodedString=" + encodedString);
//        encodedString = encodedString.trim().substring(0, encodedString.length() - TreasureLicenseConstants.MISLEAD_NUM);
//        // get origin base64 String
//        String origin = encodedString.substring(0, encodedString.indexOf("="));
//        String equals = encodedString.substring(encodedString.indexOf("="));
//
//        StringBuilder binaryString = getBinaryStringBuilder(origin);
//        // the encoded string has 1 "=", means that the binary string has appended
//        // 2 "0"
//        if (equals.length() == 1) {
//            binaryString = new StringBuilder(binaryString.substring(0, binaryString.length() - 2));
//        }
//        // the encoded string has 2 "=", means that the binary string has appended
//        // 4 "0"
//        if (equals.length() == 2) {
//            binaryString = new StringBuilder(binaryString.substring(0, binaryString.length() - 4));
//        }
//        System.out.println("binaryString=" + binaryString);
//        // convert to String
//        String charString;
//        StringBuilder resultString = new StringBuilder();
//        int beginIndex = 0;
//        int endIndex = beginIndex + 8;
//        while ((charString = binaryString.substring(beginIndex, endIndex)).length() == 8) {
//            int ascii = Integer.parseInt(charString, 2);
//            resultString.append((char) ascii);
//            beginIndex += 8;
//            endIndex += 8;
//            if (endIndex > binaryString.length()) {
//                break;
//            }
//        }
//        String resultStr = resultString.toString();
//        System.out.println("resultStr=" + resultStr);
//        String resultStrDe = resultStr;
//        if (resultStr.contains(TreasureLicenseConstants.AUTH_CHAR)) {
//            String[] split = resultStr.split(TreasureLicenseConstants.AUTH_CHAR);
//            int digit = Integer.parseInt(split[0]);
//            resultStrDe = split[0] + TreasureLicenseConstants.AUTH_CHAR + subDigitToEachChar(split[1], digit);
//        }
//        return resultStrDe;
//    }
//
//}
