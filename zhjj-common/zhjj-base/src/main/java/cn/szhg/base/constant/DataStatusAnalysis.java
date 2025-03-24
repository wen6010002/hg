package cn.szhg.base.constant;

public final class DataStatusAnalysis {

    /**
     * 已处理
     */
    public final static Integer UNPROCESSED = 0;

    /**
     * 处理中
     */
    public final static Integer PROCESSING = 1;

    /**
     * 已处理
     */
    public final static Integer PROCESSED = 2;

    /**
     * 作废
     */
    public final static Integer INVALID = 3;

    public final static String UNPROCESSED_STR = "已处理";

    public final static String TEMP = "暂存";

    public final static String TO_VERIFY_STR = "待处理";

    public final static String TO_VERIFY_STATION_STR = "转派驻";

    public final static String WAIT_TURN_CLUE_STR = "待转线索";

    public final static String TURN_CLUE_STR = "转线索";

    public final static String VERIFIED_STR = "已核实";

    public final static String INVALID_STR = "作废";

    public final static String NO_PROBLEM = "办结无问题";
}
