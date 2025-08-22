package cn.szhg.profile.featureExtract.utils;

import cn.szhg.profile.featureExtract.domain.dto.*;

import java.util.Arrays;
import java.util.List;

public class rowToStringListUtil {
    public static List<String> rowToStringList(InspectionDataDTO row) {
        return Arrays.asList(
                row.getXCode(),
                row.getXName(),
                row.getTime(),
                convertToString(row.getPTime()),
                row.getPCode(),
                row.getPName(),
                row.getGName(),
                row.getCodeTs(),
                row.getPDept(),
                row.getDistrict(),
                row.getIEFlag(),
                convertToString(row.getResTotal()),
                row.getEntryId());
    }

    public static List<String> rowToStringList(ExaminationDataDTO row) {
        return Arrays.asList(
                row.getXName(),
                row.getXCode(),
                row.getProcEr(),
                row.getProcEr(),
                convertToString(row.getResTotal()),
                row.getTime(),
                convertToString(row.getPTime()),
                row.getIeFlag(),
                row.getEntryId());
    }

    public static List<String> rowToStringList(CheckDataDTO row) {
        return Arrays.asList(
                row.getGName(),
                row.getCodeTs(),
                row.getPCode(),
                row.getPCode(),
                convertToString(row.getResTotal()),
                row.getTime(),
                row.getTime(),
                row.getIeFlag(),
                row.getEntryId());
    }

    public static List<String> rowToStringList(MainAndGoodsDTO row) {
        return Arrays.asList(
                row.getXCode(),
                row.getXName(),
                row.getTime(),
                row.getTime(),
                row.getPCode(),
                row.getPName(),
                row.getGName(),
                row.getCodeTs(),
                row.getPDept(),
                row.getDistrict(),
                row.getIEFlag(),
                convertToString(row.getInspecNum()),
                convertToString(row.getVeriNum()),
                convertToString(row.getVeriRate()),
                row.getEntryId()
        );
    }

    public static List<String> rowToStringList(AuditCapabilityDataDTO row) {
        return Arrays.asList(
                row.getXCode(),
                row.getXName(),
                row.getTime(),
                row.getTime(),
                row.getProcEr(),
                row.getProcEr(),
                row.getGName(),
                row.getCodeTs(),
                row.getIEFlag(),
                convertToString(row.getExamNum()),
                row.getEntryId()
        );
    }

    public static List<String> rowToStringList(ImageAuditDataDTO row) {
        return Arrays.asList(
                row.getXCode(),
                row.getXName(),
                row.getPCode(),
                row.getPCode(),
                row.getGName(),
                row.getCodeTs(),
                row.getIEFlag(),
                convertToString(row.getAudiNum()),
                convertToString(row.getAudiErrorNum()),
                convertToString(row.getAudiRate()),
                row.getTime(),
                row.getTime(),
                row.getEntryId()
        );
    }

    // 统一转换为 String（支持 Integer、LocalDateTime、String 等）
    public static String convertToString(Object value) {
        return value == null ? null : value.toString();
    }
}
