package cn.szhg.smartbrain.modeling.entity.enums;

public enum HandelStatus {

    PROCESSED(1, "已处理"),
    UNTREATED(0, "未处理"),
    FINISHED(2, "了结"),
    VERIFICATION(3, "转核实"),
    FOCUS(4, "重点关注"),
    TEMPORARILY(5, "暂存"),

    WITHDRAW(6, "撤回"),

    ;


    private final Integer code;
    private final String info;

    HandelStatus(Integer code, String info)
    {
        this.code = code;
        this.info = info;
    }

    public Integer getCode()
    {
        return code;
    }
}