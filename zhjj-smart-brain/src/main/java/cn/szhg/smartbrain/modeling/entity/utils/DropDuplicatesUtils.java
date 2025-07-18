package cn.szhg.smartbrain.modeling.entity.utils;

import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;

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
     * 旅检查验-按照查验任务进行去重
     * @param travelResponseDetailVos 输入的列表
     * @return 去重后的列表
     */
    public static List<TravelResponseDetailVo> dropDuplicatesTravelForRecord(List<TravelResponseDetailVo> travelResponseDetailVos) {
        Map<String, TravelResponseDetailVo> uniqueByRecordId = new LinkedHashMap<>();
        for (TravelResponseDetailVo vo : travelResponseDetailVos) {
            uniqueByRecordId.putIfAbsent(vo.getInspectionInfoNo(), vo);
        }
        List<TravelResponseDetailVo> uniqueList = new ArrayList<>(uniqueByRecordId.values());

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


    /**
     * 查验集中度、查验改派集中度
     * 散点审批科长去重，用于散点
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    public static void processDuplicatesAndSetChief(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /** 根据运输方式进行去重*/
        if (checkDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(responseVoList);
        } else if (checkDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForConta(responseVoList);
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(responseVoList);
        }
    }


    /**
     * 动植检查验能力
     * 散点审批科长去重，用于散点
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    public static void processDuplicatesAndSetChiefAni(animalPlantDetailRequestDto animalPlantDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /** 根据运输方式进行去重*/
        if (animalPlantDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(responseVoList);
        } else if (animalPlantDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForConta(responseVoList);
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(responseVoList);
        }
    }

    /**
     * 查验集中度、查验改派集中度、审像集中度
     * 去重并统一key,用于查验审批统计
     * @param  responseVoList 当前企业列表
     * @param  allResponseVoList 全部企业列表
     * @return 去重并定义后的列表
     */
    public static void processDuplicatesAndSetOnlyKey(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList, List<CheckDetailResponseVo> allResponseVoList) {
        /** 根据运输方式进行去重*/
        if (checkDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getVeLicense() + vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getVeLicense() + vo.getManifestId());
            }
        } else if (checkDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForConta(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForConta(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getContaId() + vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getContaId() + vo.getManifestId());
            }
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getManifestId());
            }
        }
    }

    /**
     * 查验集中度、查验改派集中度
     * 散点查验人员去重，用于散点
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    public static void processDuplicatesAndSetCheckPerson(CheckDetailRequestDto checkDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /** 根据运输方式进行去重*/
        if (checkDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicenseCheckPerson(responseVoList);
        } else if (checkDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForContaCheckPerson(responseVoList);
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestIdCheckPerson(responseVoList);
        }
    }


    /**
     * 动植检查验能力
     * 散点查验人员去重，用于散点
     * @param  responseVoList 当前企业列表
     * @return 去重并定义后的列表
     */
    public static void processDuplicatesAndSetCheckPersonAni(animalPlantDetailRequestDto animalPlantDetailRequestDto, List<CheckDetailResponseVo> responseVoList) {
        /** 根据运输方式进行去重*/
        if (animalPlantDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicenseCheckPerson(responseVoList);
        } else if (animalPlantDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForContaCheckPerson(responseVoList);
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestIdCheckPerson(responseVoList);
        }
    }


    /**
     * 跨境电商查验-按照提运单进行去重
     * @param crossFocusDetailResponseVo 输入的列表
     * @return 去重后的列表
     */
    public static List<CrossFocusDetailResponseVo>  dropDuplicatesForBill(List<CrossFocusDetailResponseVo>  crossFocusDetailResponseVo) {
        Map<String, CrossFocusDetailResponseVo> uniqueByEntryId = new LinkedHashMap<>();
        for (CrossFocusDetailResponseVo vo : crossFocusDetailResponseVo) {
            uniqueByEntryId.putIfAbsent(vo.getBillNo(), vo);
        }
        List<CrossFocusDetailResponseVo> uniqueList = new ArrayList<>(uniqueByEntryId.values());

        return uniqueList;
    }



    /**
     * 动植检查验能力
     * 去重并统一key,用于查验审批统计
     * @param  responseVoList 当前企业列表
     * @param  allResponseVoList 全部企业列表
     * @return 去重并定义后的列表
     */
    public static void processDuplicatesAndSetOnlyKeyAni(animalPlantDetailRequestDto animalPlantDetailRequestDto, List<CheckDetailResponseVo> responseVoList, List<CheckDetailResponseVo> allResponseVoList) {
        /** 根据运输方式进行去重*/
        if (animalPlantDetailRequestDto.getTrafMode().equals(ParamsType.ROAD_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForVeLicense(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getVeLicense() + vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getVeLicense() + vo.getManifestId());
            }
        } else if (animalPlantDetailRequestDto.getTrafMode().equals(ParamsType.WATER_TRANSPORT.getCode())) {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForConta(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForConta(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getContaId() + vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getContaId() + vo.getManifestId());
            }
        } else {
            responseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(responseVoList);
            allResponseVoList = DropDuplicatesUtils.dropDuplicatesForManifestId(allResponseVoList);
            for (CheckDetailResponseVo vo : responseVoList) {
                vo.setOnlyKey(vo.getManifestId());
            }
            for (CheckDetailResponseVo vo : allResponseVoList) {
                vo.setOnlyKey(vo.getManifestId());
            }
        }
    }
}
