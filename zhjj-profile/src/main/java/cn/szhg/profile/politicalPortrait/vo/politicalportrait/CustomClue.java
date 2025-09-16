package cn.szhg.profile.politicalPortrait.vo.politicalportrait;

import cn.szhg.base.enums.CustomsEnum;
import lombok.Data;

@Data
public class CustomClue {

    private String id;

    private String status;

    private String customAndDept;

    private String customCode;

    private String object;

    private String scenes;

    private String model;

    private String clueDate;

    private String url;

    private Integer version;

    public String getCustomAndDept() {
        return CustomsEnum.getCustomNameByCode(this.customCode);
    }

}
