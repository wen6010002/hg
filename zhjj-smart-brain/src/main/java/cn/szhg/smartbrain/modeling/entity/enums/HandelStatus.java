package cn.szhg.smartbrain.modeling.entity.enums;

public enum HandelStatus {

    PROCESSED(1, "已处理"),
    ALL_PROCESSED(-2, "全部已处理"),
    COMPLETELY_UNPROCESSED(-1, "完全未处理"),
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

    public String getInfo()
    {
        return info;
    }


    /**
     * 根据代码值获取对应的枚举实例
     * @param code 代码值
     * @return 对应的枚举实例，如果未找到则返回null
     */
    public static  HandelStatus fromCode(Integer code) {
        for (HandelStatus status : HandelStatus.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}