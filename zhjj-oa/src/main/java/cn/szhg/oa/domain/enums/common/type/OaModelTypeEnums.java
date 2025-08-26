package cn.szhg.oa.domain.enums.common.type;

import lombok.Getter;

@Getter
public enum OaModelTypeEnums {

    /*
      1：智慧巡察 zhxc
     */
//    ZHXC("智慧巡察", "zhxc"),
//    ZHXC("智慧巡察", "zhxc"),


    /**
     * 党廉模块
     */
    DFLJ("党风廉政意见申请", "dflj");




    /**
     * 类型标签
     */
    private final String modelName;
    /**
     * 类型代码
     */
    private final String code;


    OaModelTypeEnums(String code, String modelName) {
        this.code = code;
        this.modelName = modelName;
    }
}
