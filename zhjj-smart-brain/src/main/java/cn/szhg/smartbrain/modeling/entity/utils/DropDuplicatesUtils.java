package cn.szhg.smartbrain.modeling.entity.utils;

import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import java.util.*;

public class DropDuplicatesUtils {
    /**
     * 货运查验-按照报关单进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForEntry(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByEntryId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByEntryId.putIfAbsent(vo.getEntryId(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByEntryId.values());

        return uniqueList;
    }


    /**
     * 货运查验-按照报关单+查验人员进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForEntryCheckPerson(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByEntryId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByEntryId.putIfAbsent(vo.getEntryId() + vo.getOnlyPerson(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByEntryId.values());

        return uniqueList;
    }


    /**
     * 货运查验-按照查验任务进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForRecord(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByRecordId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByRecordId.putIfAbsent(vo.getInspectionRecordNo(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

        return uniqueList;
    }

    /**
     * 货运查验-按照车牌+舱单进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForVeLicense(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByRecordId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByRecordId.putIfAbsent(vo.getVeLicense() + vo.getManifestId(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

        return uniqueList;
    }


    /**
     * 货运查验-按照车牌+舱单+查验人员进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForVeLicenseCheckPerson(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByRecordId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByRecordId.putIfAbsent(vo.getVeLicense() + vo.getManifestId()+ vo.getOnlyPerson(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

        return uniqueList;
    }

    /**
     * 货运查验-按照柜号+舱单进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForConta(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByRecordId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByRecordId.putIfAbsent(vo.getContaId() + vo.getManifestId(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

        return uniqueList;
    }

    /**
     * 货运查验-按照柜号+舱单+查验人员进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForContaCheckPerson(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByRecordId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByRecordId.putIfAbsent(vo.getContaId() + vo.getManifestId()+ vo.getOnlyPerson(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

        return uniqueList;
    }

    /**
     * 货运查验-按照舱单进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForManifestId(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByRecordId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByRecordId.putIfAbsent(vo.getManifestId(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

        return uniqueList;
    }


    /**
     * 货运查验-按照舱单+查验人员进行去重
     * @param checkDetailResponseVoList 输入的列表
     * @return 去重后的列表
     */
    public static List<CheckDetailResponseVo> dropDuplicatesForManifestIdCheckPerson(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        Map<String, CheckDetailResponseVo> uniqueByRecordId = new LinkedHashMap<>();
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            uniqueByRecordId.putIfAbsent(vo.getManifestId()+ vo.getOnlyPerson(), vo);
        }
        List<CheckDetailResponseVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

        return uniqueList;
    }
}
