//package cn.szhg.tduck.handle;
//
//import cn.hutool.core.date.DatePattern;
//import cn.hutool.core.date.DateUtil;
//import cn.hutool.core.io.FileUtil;
//import cn.hutool.core.util.ObjectUtil;
//
//import cn.szhg.tduck.treasure.constants.TreasureLicenseConstants;
//import jakarta.annotation.PostConstruct;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.io.BufferedReader;
//import java.io.File;
//import java.io.FileReader;
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//import java.util.Random;
//
///**
// * @Author: LiHuaZhi
// * @Date: 2021/8/20 15:38
// * @Description:
// **/
//@Component
//@Slf4j
//public class LicenseHandler {
//
//    /**
//     * 证书的文件路径，初始化时赋值为jar运行的当前目录
//     */
//    private String licenseFilePath = "";
//    /**
//     * 证书授权的有效天数*
//     */
//    @Value("${license.validDays: 30}")
//    private Integer validDays = 90;
//    /**
//     * 初始化时赋值licenseFilePath为jar运行的当前目录
//     */
//    @PostConstruct
//    public void init() {
//        // 获取jar运行的当前目录
//        String currentPath = System.getProperty("user.dir");
//        String licenceName = "license.txt";
//        licenseFilePath = currentPath + File.separator + licenceName;
//    }
//
//    /**
//     * 读取证书数据，判断当前时间是否在有效期内
//     *
//     * @return 是否有效
//     */
//    public boolean loadLicense() {
//        File licenseFile = FileUtil.file(licenseFilePath);
//        String firstCode = getAuthCode();
//        String lastCode = getLastCode();
//        if (licenseFile.exists()) {
//            return isValid(firstCode, lastCode);
//        }
//        return false;
//    }
//
//    /**
//     * 写入数据的代码
//     *
//     * @param code 代码
//     * @return 写入是否成功
//     */
//    public boolean writeLicense(String code) {
//        File licenseFile = FileUtil.file(licenseFilePath);
//        if (!licenseFile.exists()) {
//            try {
//                boolean createFlag = licenseFile.createNewFile();
//                if (!createFlag) {
//                    return false;
//                }
//            } catch (IOException e) {
//                log.info("LicenseHandler.writeLicense error:{}", e.getMessage());
//                return false;
//            }
//        }
//        FileUtil.appendString(code.trim() + "\n", licenseFile, StandardCharsets.UTF_8);
//        return true;
//    }
//
//    /**
//     * 生成授权码*
//     *
//     * @param code 时间
//     * @return 授权码
//     */
//    public String generateLicense(String code) {
//        String authCodeOrigin = new Random().nextInt(10) + TreasureLicenseConstants.AUTH_CHAR + code;
//        System.out.println("authCodeOrigin=" + authCodeOrigin);
//        return Base64Utils.getInstance().encode(authCodeOrigin);
//    }
//
//    /**
//     * 给证书授权
//     *
//     * @param authCode 授权代码
//     * @return 是否授权成功
//     */
//    public boolean authLicense(String authCode) {
//        File licenseFile = FileUtil.file(licenseFilePath);
////        证书文件不存在，则新建并写入
//        if (!licenseFile.exists()) {
//            return writeLicense(authCode);
//        } else {
////            证书文件存在，则判断内部数据是否有效
//            String firstCode = getAuthCode();
//            String lastCode = getLastCode();
////            证书存在，没有数据，则写入授权码
//            if (ObjectUtil.isNull(firstCode)) {
//                return writeLicense(authCode);
//            } else {
////                证书存在则判断数据是否有效
//                return newAuthCodeIsValid(firstCode, lastCode, authCode);
//            }
//        }
//    }
//
//    /**
//     * 判断当前时间是否在有效期内*
//     *
//     * @param codeAuth 授权码开始时间
//     * @param codeLast 系统码上次存入时间
//     * @return 是否有效
//     */
//    public boolean isValid(String codeAuth, String codeLast) {
//        if (ObjectUtil.isNull(codeAuth) || ObjectUtil.isNull(codeLast)) {
//            return false;
//        }
//        String codeAuthOrigin = Base64Utils.getInstance().decode(codeAuth);
//        String codeLastOrigin = Base64Utils.getInstance().decode(codeLast);
//        Date authDate;
//        Date lastDate;
//        if (codeAuthOrigin.contains(TreasureLicenseConstants.AUTH_CHAR)) {
//            authDate = getDateByCode(codeAuthOrigin, TreasureLicenseConstants.AUTH_CHAR);
//            if (ObjectUtil.isNull(authDate)) {
//                return false;
//            }
//        } else {
//            return false;
//        }
//        if (codeLastOrigin.contains(TreasureLicenseConstants.AUTH_CHAR)) {
//            lastDate = getDateByCode(codeLastOrigin, TreasureLicenseConstants.AUTH_CHAR);
//            if (ObjectUtil.isNull(lastDate)) {
//                return false;
//            }
//        } else if (codeLastOrigin.contains(TreasureLicenseConstants.SYS_CHAR)) {
//            lastDate = getDateByCode(codeLastOrigin, TreasureLicenseConstants.SYS_CHAR);
//            if (ObjectUtil.isNull(lastDate)) {
//                return false;
//            }
//        } else {
//            return false;
//        }
//        //  获取当前时间
//        Date currenDate = DateUtil.date();
//        Date authEndDate = DateUtil.offsetDay(authDate, validDays);
//        //  判断当前时间是否有效，有效则加密存储到证书
//        if (authDate.before(currenDate) && lastDate.before(currenDate) && authEndDate.after(currenDate)) {
//            String currentDateStr = getSysDateStr(currenDate);
//            writeLicense(Base64Utils.getInstance().encode(currentDateStr));
//            return true;
//        }
//        return false;
//    }
//
//    /**
//     * 判断当前时间是否在有效期内*
//     *
//     * @param codeAuth 授权码开始时间
//     * @param codeLast 系统码上次存入时间
//     * @return 是否有效
//     */
//    public boolean newAuthCodeIsValid(String codeAuth, String codeLast, String newCodeAuth) {
//        String codeAuthOrigin = Base64Utils.getInstance().decode(codeAuth);
//        String codeLastOrigin = Base64Utils.getInstance().decode(codeLast);
//        String newCodeAuthOrigin = Base64Utils.getInstance().decode(newCodeAuth);
//        Date authDate;
//        Date newAuthDate;
//        Date lastDate;
//        if (codeAuthOrigin.contains(TreasureLicenseConstants.AUTH_CHAR)) {
//            authDate = getDateByCode(codeAuthOrigin, TreasureLicenseConstants.AUTH_CHAR);
//            if (ObjectUtil.isNull(authDate)) {
//                return false;
//            }
//        } else {
//            return false;
//        }
//        if (newCodeAuthOrigin.contains(TreasureLicenseConstants.AUTH_CHAR)) {
//            newAuthDate = getDateByCode(newCodeAuthOrigin, TreasureLicenseConstants.AUTH_CHAR);
//            if (ObjectUtil.isNull(newAuthDate)) {
//                return false;
//            }
//        } else {
//            return false;
//        }
//        if (codeLastOrigin.contains(TreasureLicenseConstants.AUTH_CHAR)) {
//            lastDate = getDateByCode(codeLastOrigin, TreasureLicenseConstants.AUTH_CHAR);
//            if (ObjectUtil.isNull(lastDate)) {
//                return false;
//            }
//        } else if (codeLastOrigin.contains(TreasureLicenseConstants.SYS_CHAR)) {
//            lastDate = getDateByCode(codeLastOrigin, TreasureLicenseConstants.SYS_CHAR);
//            if (ObjectUtil.isNull(lastDate)) {
//                return false;
//            }
//        } else {
//            return false;
//        }
//        // 判断当前时间是否有效，有效则加密存储到证书
//        if (authDate.before(newAuthDate) && lastDate.before(newAuthDate)) {
//            String newAuthDateStr = getSysDateStr(newAuthDate);
//            FileUtil.del(licenseFilePath);
//            writeLicense(Base64Utils.getInstance().encode(newAuthDateStr));
//            return true;
//        }
//        return false;
//    }
//
//    /**
//     * 获取初始的授权码
//     *
//     * @return 初始的授权码
//     */
//    public String getAuthCode() {
//        File licenseFile = FileUtil.file(licenseFilePath);
//        if (licenseFile.exists()) {
//            try (BufferedReader reader = new BufferedReader(new FileReader(licenseFilePath))) {
//                return reader.readLine();
//            } catch (IOException e) {
//                log.info("LicenseHandler.getAuthCode error:{}", e.getMessage());
//            }
//        }
//        return null;
//    }
//
//    /**
//     * 获取最新的授权码
//     *
//     * @return 最新的授权码
//     */
//    public String getLastCode() {
//        File licenseFile = FileUtil.file(licenseFilePath);
//        if (licenseFile.exists()) {
//            try (BufferedReader reader = new BufferedReader(new FileReader(licenseFilePath))) {
//                String currentLine;
//                String lastCode = null;
//                while ((currentLine = reader.readLine()) != null) {
//                    // 最后一行就在这里
//                    lastCode = currentLine;
//                }
//                return lastCode;
//            } catch (IOException e) {
//                log.info("LicenseHandler.getLastCode error:{}", e.getMessage());
//            }
//        }
//        return null;
//    }
//
//
//    /**
//     * 根据码获取时间*
//     *
//     * @param code      码
//     * @param splitChar 分割符
//     * @return 时间
//     */
//    public Date getDateByCode(String code, String splitChar) {
//        String[] sp = code.split(splitChar);
//        if (sp.length > 1 && ObjectUtil.isNotNull(sp[1])) {
//            try {
//                return DateUtil.parse(sp[1]);
//            } catch (Exception e) {
//                log.info("LicenseHandler.getDateByCode error: {}", e.getMessage());
//                return null;
//            }
//        }
//        return null;
//    }
//
//    /**
//     * 根据时间生成系统时间码*
//     *
//     * @param date 时间
//     * @return 系统时间码
//     */
//    public String getSysDateStr(Date date) {
//        if (ObjectUtil.isNull(date)) {
//            return null;
//        }
//        String format = DateUtil.format(date, DatePattern.PURE_DATE_PATTERN);
//        return new Random().nextInt(10) + TreasureLicenseConstants.SYS_CHAR + format;
//    }
//}
