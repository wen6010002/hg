package cn.szhg.oa.domain.service.common;

import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 系统流程表服务接口
 * @author lichong
 * @since 2025-08-21
 */
public interface SysProcessService extends IService<SysProcess> {


    /**
     * 添加保存草稿流程
     * @param mainId                 主表id
     * @param mainType               主表类型
     * @param stageCreatorId         巡察整改用于多阶段回退到阶段创建人用户ID
     * @return 是否添加成功
     */
    Boolean saveDraft(String mainId,
                      OaModelTypeEnums mainType,
                      String stageCreatorId);



    /**
     * 提交审批流程
     * @param preProcessId            上一个流程的id
     * @param expectObjDeptId         下一操作人部门
     * @param mainType                 主表类型
     * @return 是否添加成功
     */
    Boolean submit(String preProcessId,
                   String expectObjDeptId,
                   OaModelTypeEnums mainType);


    /**
     * 生成待审批记录
     * @param preProcessId            上一个流程的id
     * @param expectObjDeptId         下一操作人部门
     * @param expectObjId             下一操作人id
     * @param expectObjName           下一操作人名称
     * @param checkType               部门还是个人审批
     * @param mainBeforeStatus        审批前状体
     * @param mainAfterStatus         当前后状态
     * @return 是否添加成功
     */
    Boolean generateTodoProcess(String preProcessId,
                               String expectObjDeptId,
                               String expectObjId,
                               String expectObjName,
                               ProcessCheckTypeEnums checkType,
                               Integer mainBeforeStatus,
                               Integer mainAfterStatus);



    /**
     * 审批
     * @param processId 待办流程id
     * @param checkUserId 待办流程id
     * @return 是否添加成功
     */
    Boolean check(String processId,
            String checkUserId,
            String checkUserInfo,
            ProcessOperateTypeEnums operateType,
            String opinion,
            String nextProcessId,
            Integer afterMainStatus,
            String info);



    /**
     * 办结审批流程
     * @param beforeMainStatus 审批前状态
     * @param afterMainStatus  审批后状态
     * @param preProcessId     代办流程id
     * @return 是否添加成功
     */
    Boolean completeProcess(
            Integer beforeMainStatus,
            Integer afterMainStatus,
            String  preProcessId
    );





    /**
     * 撤回审批流程
     * @param stageCreatorId 阶段id
     * @param mainId 主表id
     * @return 是否添加成功
     */
    Boolean revokeCheck(String stageCreatorId, String mainId);



}
