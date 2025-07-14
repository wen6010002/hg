//package cn.szhg.tduck.treasure.util;
//
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//
//public class SqlExtUtils {
//
//    public static String date_format(String date,String pattern){
//            if (date != null) {
//                    SimpleDateFormat sdf = new SimpleDateFormat(pattern);
//                    try {
//                       Date temp = sdf.parse(date);
//                       return sdf.format(temp)+" 00:00:00";
//                   } catch ( ParseException e) {
//                       e.printStackTrace();
//                   }
//           }
//            return "";
//        }
//
//    public static String date_format1(String date,String pattern){
//        if (date != null) {
//            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
//            try {
//                Date temp = sdf.parse(date);
//                return sdf.format(temp);
//            } catch ( ParseException e) {
//                e.printStackTrace();
//            }
//        }
//        return "";
//    }
//
//    public static void main(String[] args) {
//        System.out.println(date_format("2024-04-09 14:40:23","yyyy-MM-dd"));
//    }
//}
