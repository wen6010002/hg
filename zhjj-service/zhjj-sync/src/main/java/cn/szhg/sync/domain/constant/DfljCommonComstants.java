package cn.szhg.sync.domain.constant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 党风廉政模块通用的静态属性值
 */
public class DfljCommonComstants {

    // 申请党风廉政记录时保存操作，状态未提交
    public static final String ADDRECORD_SAVE = "save";
    // 申请党风廉政记录时提交操作，状态待审核
    public static final String ADDRECORD_SUBMIT = "submit";

    public static final String PERSON_RANK_FLAG_UP = "1";
    public static final String PERSON_RANK_FLAG_DOWN = "0";


    public static final String IS_OR_NOT_PAIZHU_YES = "0"; // 是派驻组的
    public static final String IS_OR_NOT_PAIZHU_NO = "1"; // 不是派驻组的，是监察室的

    public static final String NORMAL_RECORD_1 = "1"; // 正常的记录状态
    public static final String DEL_RECORD_0 = "0"; // 被删除的记录状态


    //用户群体审批操作的时相关状态定义
    public static final String STATUS_NO_COMMIT = "0"; // 隶属关未提交状态

    public static final String STATUS_COMMIT = "1"; // 隶属关待审核状态

    public static final String STATUS_PAIZHU_WAIT_FOR_RECIEVE = "2"; // 待派驻组组长受理

    public static final String STATUS_WAIT_FOR_ZHIPAI = "7";  // 待指派办理人员

    public static final String STATUS_PAIZHU_WAIT_FOR_HANDLER = "3"; // 待派驻组组员办理

    public static final String STATUS_PAIZHU_WAIT_FOR_APPROVE = "4"; //待派驻组审批（审批函文件）
    public static final String STATUS_WAIT_FOR_SEAL = "8"; // 待签章状态

    public static final String STATUS_FINISH = "5"; //已办理 函文件公开
    public static final String STATUS_FINISH_ABOLISH = "20"; //已办理后被废除


    public static final String STATUS_PAIZHU_WAIT_FOR_JIANCHA__KEZHANG_RECIEVE = "6"; // 派驻申请协查待监察室科长受理

    public static final String STATUS_PAIZHU_WAIT_FOR_GENERATE_PFORFILE = "10"; // 监察室回复后，待派驻组生成函

    public static final String STATUS_PAIZHU_XIECHA_WAIT_FOR_APPROVE = "16"; // 派驻申请协查，待审批

    public static final String STATUS_ZHINENG_NO_COMMIT = "11"; // 职能部门未提交

    public static final String STATUS_ZHINENG_COMMIT = "12"; // 职能部门提交待审核

    public static final String STATUS_ZHINENG_WAIT_FOR_JIANCHA_RECIEVE = "13";// 职能部门提交待监察室科长受理

    public static final String STATUS_WAIT_FOR_JIANCHA_HANDLER = "14"; // 待监察室科员办理

    public static final String STATUS_WAIT_FOR_JIANCHA_APPROVE = "15"; // 待监察室审批

    /**
     * 根据主表以上状态进行分类
     */

    /**
     * 辅助查询状态字段（0:职能部门办理中 1：隶属关办理中 2：监察室办理中 3：派驻组办理中 4：已办结）
     */

    // 0:职能部门办理中   STATUS_ZHINENG_COMMIT
    public static final String CHECK_RESULT_ZHINENG_HANDING = "0";
    // 1：隶属关办理中    STATUS_COMMIT
    public static final String CHECK_RESULT_LISHUGUAN_HANDING = "1";
    // 2：监察室办理中    STATUS_PAIZHU_WAIT_FOR_JIANCHA__KEZHANG_RECIEVE    STATUS_ZHINENG_WAIT_FOR_JIANCHA_RECIEVE
    // STATUS_WAIT_FOR_JIANCHA_HANDLER   STATUS_WAIT_FOR_JIANCHA_APPROVE
    public static final String CHECK_RESULT_JIANCHASHI_HANDING = "2";
    // 3：派驻组办理中    STATUS_PAIZHU_WAIT_FOR_RECIEVE   STATUS_PAIZHU_WAIT_FOR_HANDLER
    //  STATUS_PAIZHU_WAIT_FOR_APPROVE  STATUS_PAIZHU_WAIT_FOR_GENERATE_PFORFILE   STATUS_PAIZHU_XIECHA_WAIT_FOR_APPROVE
    public static final String CHECK_RESULT_PAIZHU_HANDING = "3";
    // 4：已办结
    public static final String CHECK_RESULT_FINISH = "4";
    // 5：已废除
    public static final String CHECK_RESULT_FINISH_ABOLISH = "5";

    /**
     * 用户群体的身份标志，主要是判断是深圳海关职能部门科员还是隶属关科员
     */
    public static final String USER_FLAG_LISHUGUAN = "0"; // 隶属关科员标志
    public static final String USER_FLAG_ZHINENG = "1"; // 深圳海关职能部门科员标志

    /**
     * 是否是协查的标志
     */
    public static final String PAIZHU_XIECHA_FLAG_0 = "0";// 不是协查
    public static final String PAIZHU_XIECHA_FLAG_1 = "1";// 是协查


    /**
     * 用户群体提交申请时，添加成员信息或者删除成员信息标志
     */
    public static final String STATUS_DELETE = "delete";

    public static final String STATUS_ADD = "add";

    /**
     * dflj_operator表中审核状态
     */

    public static final String STATUS_OPERATOR_DENY = "0"; // 审核不通过

    public static final String STATUS_OPERATOR_AGREE = "1"; // 审核通过

    public static final String STATUS_OPERATOR_WAIT_FOR_RECIEVE = "2"; //未处理

    /**
     * dflj_audit表中的操作状态 历史记录表
     */

    public static final String STATUS_AUDIT_WAIT_FOR_RECIEVE = "0"; // 未处理

    public static final String STATUS_AUDIT_DENY = "2"; // 操作拒绝

    public static final String STATUS_AUDIT_AGREE = "1"; // 通过

    public static final String STATUS_AUDIT_FINAL_REPLY = "3"; //监察室审批过程结束流转，返回给派驻组的历史记录的状态


    /**
     * 审批的状态
     * <option value="1">呈报上级审批</option>
     * <option value="0">通过</option>
     * <option value="2">退回</option>
     */
    public static final String STATUS_AUDIT_TURNTO_NEXT = "1";
    public static final String STATUS_AUDIT_FANKUI = "0";
    public static final String STATUS_AUDIT_ROLL_BACK = "2";


    /**
     * 是否生成函的标志
     */
    public static final String STATUS_PROFILE_CREATE_FLAG_0 = "0"; // 未生成
    public static final String STATUS_PROFILE_CREATE_FLAG_1 = "1"; // 已生成

    /**
     * 深大管理员用户名
     */
    public static final String SZHG_ADMIN_USERNAME = "5317901";


    /**
     * 领导审批状态流程集合
     */
    public static Map<String, Map<String, String>> managerFlowMap;
    public static Map<String, Map<String, String>> employeeFlowMap;

    static {
        /**
         * 用户的身份标志
         * 	G00  --> 关内领导
         * 	G01  --> 派驻组组长
         * 	G02  --> 监察室案管科科长
         * 	G03  --> 监察室案管科主任
         */
        managerFlowMap = new HashMap<>();
        // 关内领导审批状态变化
        Map<String, String> G00Map = new HashMap<>();
        G00Map.put("operator1", "0:领导待审批,1:派驻待受理");
        managerFlowMap.put("G00", G00Map);
        // 派驻组组长受理状态变化
        Map<String, String> G01Map = new HashMap<>();
        G01Map.put("operator1", "1:派驻待受理,2:派驻待办理");
        G01Map.put("operator2", "8:生成函待组长审批,9:派驻组组长审批完成");
        managerFlowMap.put("G01", G01Map);
        // 监察室案管科科长处理状态
        Map<String, String> G02Map = new HashMap<>();
        G02Map.put("operator1", "3:协查待受理,4:协查待办理");
        // 协查办理完成待科长审批
        G02Map.put("operator2", "5:协查完成待审批,6:待主任审批");
        G02Map.put("operator3", "10:生成函待科长审批,13:生成函待主任审批");
        managerFlowMap.put("G02", G02Map);
        // 科长审批完成待主任审批
        Map<String, String> G03Map = new HashMap<>();
        G03Map.put("operator1", "6:待主任审批,7:待监察室科员生成函"); // 职能部门申请记录，需要监察室生成函
        G03Map.put("operator2", "6:待主任审批,11:待派驻组生成函"); // 协查过程完成，直接回复派驻组（组长和组员都能看到）
        G03Map.put("operator3", "13:生成函待主任审批,14:监察室主任审批完成");// 监察室主任审批完成，回到科员发出函
        managerFlowMap.put("G03", G03Map);

        /**
         * 处理人的身份标志
         */
        employeeFlowMap = new HashMap<>();
        // 派驻组人员办理
        Map<String, String> K00Map = new HashMap<>();
        K00Map.put("operator1", "2:派驻待办理,3:协查待受理");
        K00Map.put("operator2", "2:派驻待办理,8:生成函待组长审批");
        K00Map.put("operator3", "9:派驻组组长审批完成,12:已办理"); // 派驻组组长审批完成，回到科员发出函，办理流程结束。
        employeeFlowMap.put("K00", K00Map);

        // 监察室人员办理
        Map<String, String> K01Map = new HashMap<>();
        K01Map.put("operator1", "4:协查待办理,5:协查完成待审批");
        K01Map.put("operator2", "7:待监察室科员生成函,10:生成函待科长审批");  // 监察室主任审批通过，制作函给科长审批
        K01Map.put("operator3", "14:监察室主任审批完成,15:已办理"); // 科员发出函，办理流程结束

    }

}
