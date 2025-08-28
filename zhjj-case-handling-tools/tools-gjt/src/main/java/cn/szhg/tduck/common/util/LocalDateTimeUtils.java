//package cn.szhg.tduck.common.util;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//
//import java.time.*;
//import java.time.format.DateTimeFormatter;
//import java.time.temporal.ChronoUnit;
//import java.time.temporal.TemporalAdjusters;
//import java.time.temporal.TemporalUnit;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//
///**
// * 时间处理工具类
// *
// * @author WCR
// * @date 2022/5/16 10:24
// */
//public class LocalDateTimeUtils {
//
//    /**
//     * 获取当前时间
//     *
//     * @return 当前时间
//     */
//    public static LocalDateTime now() {
//        return LocalDateTime.now();
//    }
//
//    /**
//     * 获取指定时间是周几
//     *
//     * @param time 时间
//     * @return 周几
//     */
//    public static int week(LocalDateTime time) {
//        return time.getDayOfWeek().getValue();
//    }
//
//    /**
//     * 获取加或减N月的第一天
//     *
//     * @param num 月数
//     * @return 时间
//     */
//    public static LocalDateTime monthFirst(int num) {
//        LocalDateTime newTime = plus(LocalDateTime.now(), num, ChronoUnit.MONTHS);
//        newTime = newTime.with(TemporalAdjusters.firstDayOfMonth());
//        return getDayStart(newTime);
//    }
//
//    /**
//     * 获取加或减N月的最后天
//     *
//     * @param num 月数
//     * @return 时间
//     */
//    public static LocalDateTime monthLast(int num) {
//        LocalDateTime newTime = plus(LocalDateTime.now(), num, ChronoUnit.MONTHS);
//        newTime = newTime.with(TemporalAdjusters.lastDayOfMonth());
//        return getDayEnd(newTime);
//    }
//
//    /**
//     * 获取加或减N周的第一天
//     *
//     * @param num N周
//     * @return 获取加或减N周的第一天
//     */
//    public static LocalDateTime weekFirst(int num) {
//        int week = week(LocalDateTime.now());
//        LocalDateTime newTime = subtract(LocalDateTime.now(), week - 1, ChronoUnit.DAYS);
//        newTime = plus(newTime, num * 7L, ChronoUnit.DAYS);
//        return getDayStart(newTime);
//    }
//
//    /**
//     * 获取加或减N周的最后一天
//     *
//     * @param num N周
//     * @return 获取加或减N周的最后一天
//     */
//    public static LocalDateTime weekLast(int num) {
//        int week = week(LocalDateTime.now());
//        LocalDateTime newTime = plus(LocalDateTime.now(), 7 - week, ChronoUnit.DAYS);
//        newTime = plus(newTime, num * 7L, ChronoUnit.DAYS);
//        return getDayEnd(newTime);
//    }
//
//    /**
//     * 判断时间 ==>  t1 < t2 = true （2019-10-13 11:11:00 < 2020-11-13 13:13:00 = true）
//     *
//     * @param t1 时间1
//     * @param t2 时间2
//     * @return 是否
//     */
//    public static boolean isBefore(LocalDateTime t1, LocalDateTime t2) {
//        return t1.isBefore(t2);
//    }
//
//    /**
//     * 判断时间 ==>  t1 < t2 = true（2019-10-13 11:11:00 > 2020-11-13 13:13:00 = false）
//     *
//     * @param t1 时间1
//     * @param t2 时间2
//     * @return 是否
//     */
//    public static boolean isAfter(LocalDateTime t1, LocalDateTime t2) {
//        return t1.isAfter(t2);
//    }
//
//    /**
//     * 自构建 LocalDateTime ==> 年，月，日，时，分
//     *
//     * @param year       年
//     * @param month      月
//     * @param dayOfMonth 日
//     * @param hour       时
//     * @param minute     分
//     * @return LocalDateTime
//     */
//    public static LocalDateTime of(int year, int month, int dayOfMonth, int hour, int minute) {
//        return LocalDateTime.of(year, month, dayOfMonth, hour, minute);
//    }
//
//    /**
//     * 自构建 LocalDateTime ==> 年，月，日，时，分，秒，毫秒（精确到9位数）
//     *
//     * @param year         年
//     * @param month        月
//     * @param dayOfMonth   日
//     * @param hour         时
//     * @param minute       分
//     * @param second       秒
//     * @param nanoOfSecond 毫秒
//     * @return LocalDateTime
//     */
//    public static LocalDateTime of(int year, int month, int dayOfMonth, int hour, int minute, int second, int nanoOfSecond) {
//        return LocalDateTime.of(year, month, dayOfMonth, hour, minute, second, nanoOfSecond);
//    }
//
//    /**
//     * Date 转 LocalDateTime
//     *
//     * @param date Date
//     * @return LocalDateTime
//     */
//    public static LocalDateTime convertDateToLocalDateTime(Date date) {
//        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
//    }
//
//    /**
//     * LocalDateTime 转 Date
//     *
//     * @param time LocalDateTime
//     * @return Date
//     */
//    public static Date convertLocalDateTimeToDate(LocalDateTime time) {
//        return Date.from(time.atZone(ZoneId.systemDefault()).toInstant());
//    }
//
//    /**
//     * 获取指定日期的毫秒
//     *
//     * @param time 时间
//     * @return 指定日期的毫秒
//     */
//    public static Long getMilliByTime(LocalDateTime time) {
//        return time.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
//    }
//
//    /**
//     * 获取指定日期的秒
//     *
//     * @param time 时间
//     * @return 指定日期的秒
//     */
//    public static Long getSecondsByTime(LocalDateTime time) {
//        return time.atZone(ZoneId.systemDefault()).toInstant().getEpochSecond();
//    }
//
//    //  获取指定时间的指定格式 ==> yyyy-MM-dd HH:mm:ss:SSS  (HH是24小时制，而hh是12小时制, ss是秒，SSS是毫秒)
//
//    /**
//     * 获取指定时间的指定格式 ==> yyyy-MM-dd HH:mm:ss:SSS  (HH是24小时制，而hh是12小时制, ss是秒，SSS是毫秒)
//     *
//     * @param time    时间
//     * @param pattern 格式
//     * @return 获取指定时间的指定格式
//     */
//    public static String formatTime(LocalDateTime time, String pattern) {
//        return time.format(DateTimeFormatter.ofPattern(pattern));
//    }
//
//    /**
//     * 日期加上一个数,根据field不同加不同值,field为ChronoUnit.*
//     *
//     * @param time   日期
//     * @param number 数量
//     * @param field  域
//     * @return 新的日期
//     */
//    public static LocalDateTime plus(LocalDateTime time, long number, TemporalUnit field) {
//        return time.plus(number, field);
//    }
//
//    /**
//     * 日期减去一个数,根据field不同减不同值,field参数为ChronoUnit.*
//     *
//     * @param time   日期
//     * @param number 数量
//     * @param field  域
//     * @return 新的日期
//     */
//    public static LocalDateTime subtract(LocalDateTime time, long number, TemporalUnit field) {
//        return time.minus(number, field);
//    }
//
//
//    /**
//     * 获取两个日期的差  field参数为ChronoUnit.*
//     *
//     * @param startTime 开始时间
//     * @param endTime   结束时间
//     * @param field     单位(年月日时分秒)
//     **/
//    public static long betweenTwoTime(LocalDateTime startTime, LocalDateTime endTime, ChronoUnit field) {
//        Period period = Period.between(LocalDate.from(startTime), LocalDate.from(endTime));
//        if (field == ChronoUnit.YEARS) {
//            return period.getYears();
//        }
//        if (field == ChronoUnit.MONTHS) {
//            return period.getYears() * 12L + period.getMonths();
//        }
//        return field.between(startTime, endTime);
//    }
//
//    /**
//     * 获取指定某一天的开始时间 00:00:00
//     *
//     * @param time 某一天
//     * @return 某一天的开始时间
//     */
//    public static LocalDateTime getDayStart(LocalDateTime time) {
//        return time.withHour(0).withMinute(0).withSecond(0).withNano(0);
//    }
//
//    /**
//     * 获取指定某一天的结束时间  23:59:59.999
//     *
//     * @param time 某一天
//     * @return 某一天的结束时间
//     */
//    public static LocalDateTime getDayEnd(LocalDateTime time) {
//        return time.withHour(23).withMinute(59).withSecond(59).withNano(999999999);
//    }
//
//    /**
//     * 获取本周周一
//     *
//     * @param time 时间
//     * @return 获取本周周一
//     */
//    public static LocalDateTime getWeekOfFirst(LocalDateTime time) {
//        return time.with(TemporalAdjusters.previous(DayOfWeek.SUNDAY)).
//                plusDays(1).withHour(0).withMinute(0).withSecond(0);
//    }
//
//    /**
//     * 获取本周周一*
//     *
//     * @param time 时间
//     * @return 获取本周周一
//     */
//    public static LocalDateTime getWeekOfLast(LocalDateTime time) {
//        return time.with(TemporalAdjusters.next(DayOfWeek.MONDAY)).
//                minusDays(1).withHour(23).withMinute(59).withSecond(59);
//    }
//
//    /**
//     * 获取本月第一天
//     *
//     * @param time 时间
//     * @return 获取本月第一天
//     */
//    public static LocalDateTime getMonthOfFirst(LocalDateTime time) {
//        LocalDateTime firstday = time.with(TemporalAdjusters.firstDayOfMonth());
//        return LocalDateTime.of(firstday.toLocalDate(), LocalTime.MIN);
//    }
//
//    /**
//     * 获取本月最后一天
//     *
//     * @param time 时间
//     * @return 获取本月最后一天
//     */
//    public static LocalDateTime getMonthOfLast(LocalDateTime time) {
//        LocalDateTime lastDay = time.with(TemporalAdjusters.lastDayOfMonth());
//        return LocalDateTime.of(lastDay.toLocalDate(), LocalTime.MAX);
//    }
//
//    /**
//     * 获取当前时间月到 +N月的所有时间，一天一条数据 List<DateDays>
//     *
//     * @param num 数量
//     * @return 获取当前时间月到 +N月的所有时间
//     */
//    public static List<DateDays> getDateDaysUpList(Integer num) {
//        LocalDateTime startTime = monthFirst(0);        // 本月第一天  00:00:00
//        LocalDateTime entTime = monthLast(num);              // 两月后的最后一天 23:59:59.999
//        // 3个月的数据
//        List<DateDays> everyDays = new ArrayList<>();
//        // 第一天数据
//        everyDays.add(new DateDays(startTime, week(startTime)));
//        while (true) {
//            // 获取一天后时间
//            LocalDateTime nextDay = plus(everyDays.get(everyDays.size() - 1).dayTime, 1, ChronoUnit.DAYS);
//            //大于两月后最后一天-跳出循环
//            if (isAfter(nextDay, entTime)) {
//                break;
//            }
//            everyDays.add(new DateDays(nextDay, week(nextDay)));
//        }
//        return everyDays;
//    }
//
//    /**
//     * 获取日期端的数据保存对象
//     *
//     * @author WCR
//     * @date 2022/5/16 10:24
//     */
//    @Data
//    @AllArgsConstructor
//    public static class DateDays {
//        //当天时间- 年月日/00:00:00
//        private LocalDateTime dayTime;
//        //当天是周几
//        private int week;
//
//    }
//
//    public static void main(String[] args) {
//        LocalDateTime now = LocalDateTime.now();
//    }
//}
//
//
