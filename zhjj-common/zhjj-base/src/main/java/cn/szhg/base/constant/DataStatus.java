package cn.szhg.base.constant;

/**
 * @author fuqiang
 * @description 数据状态
 */
public final class DataStatus {

    /**
     * 删除状态
     */
    public final static Integer DEL_STATE = 99;

    /**
     * 数据待提交
     */
    public final static Integer DATA_STORAGE_TO_SUBMIT_AUDIT = 1;

    /**
     * 错误数据
     */
    public final static Integer ERR_DATA = 0;

    /**
     * 待审核状态
     */
    public final static Integer TO_AUDIT_STATE = 2;

    /**
     * 审核完成
     */
    public final static Integer AUDIT_FINISH = 4;

    /**
     * 审核驳回
     */
    public final static Integer AUDIT_REJECTED = 3;


}
