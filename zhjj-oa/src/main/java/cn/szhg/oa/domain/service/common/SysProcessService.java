package cn.szhg.oa.domain.service.common;

import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 系统流程表服务接口
 *
 * @author lichong
 * @since 2025-08-21
 */
public interface SysProcessService extends IService<SysProcess> {


    /**
     * 添加保存草稿流程
     * @param mainId         主表id
     * @param mainType       主表类型
     * @param stageCreatorId 巡察整改用于多阶段回退到阶段创建人用户ID
     * @param url            巡察整改用于存储文件路径（可为空）
     * @param fileName       巡察整改用于存储文件名称（可为空）
     * @param minioFileName  巡察整改用于存储minio文件名称（可为空）
     * @return 是否添加成功
     */
    SysProcess saveDraft(String mainId,
                         OaModelTypeEnums mainType,
                         String stageCreatorId,
                         String url,
                         String fileName,
                         String minioFileName);


    /**
     * 提交审批流程
     * @param preProcessId    上一个流程的id
     * @param expectObjDeptId 下一操作人部门
     * @param mainType        主表类型
     * @param url             巡察整改用于存储文件路径（可为空）
     * @param fileName        巡察整改用于存储文件名称（可为空）
     * @param minioFileName   巡察整改用于存储minio文件名称（可为空）
     * @return 是否添加成功
     */
    SysProcess submit(String preProcessId,
                      String expectObjDeptId,
                      OaModelTypeEnums mainType,
                      String url,
                      String fileName,
                      String minioFileName);


    /**
     * 生成待审批记录
     * @param preProcessId     上一个流程的id
     * @param expectObjDeptId  下一操作人部门
     * @param expectObjId      下一操作人id
     * @param expectObjName    下一操作人名称
     * @param checkType        部门还是个人审批
     * @param mainBeforeStatus 审批前状体
     * @param mainAfterStatus  当前后状态
     * @param stageCreatorId   部门创建人id
     * @return 是否添加成功
     */
    SysProcess generateTodoProcess(String preProcessId,
                                   String expectObjDeptId,
                                   String expectObjId,
                                   String expectObjName,
                                   ProcessCheckTypeEnums checkType,
                                   Integer mainBeforeStatus,
                                   Integer mainAfterStatus,
                                   String stageCreatorId);


    /**
     * 审批
     * @param processId        待办流程id
     * @param checkUserId      审批人id
     * @param checkUserName    审批人姓名
     * @param operateType      操作类型
     * @param suggest          审批意见
     * @param opinion          审批意见
     * @param nextProcessId    下一个流程id
     * @param afterMainStatus  审批后状态
     * @param operateAfterInfo 操作后状态
     * @param url              巡察整改用于存储文件路径（可为空）
     * @param fileName         巡察整改用于存储文件名称（可为空）
     * @param minioFileName    巡察整改用于存储minio文件名称（可为空）
     * @return 是否添加成功
     */
    SysProcess check(String processId,
                     String checkUserId,
                     String checkUserName,
                     ProcessOperateTypeEnums operateType,
                     String suggest,
                     String opinion,
                     String nextProcessId,
                     Integer afterMainStatus,
                     String operateAfterInfo,
                     String url,
                     String fileName,
                     String minioFileName
    );


    /**
     * 办结审批流程
     * @param beforeMainStatus 审批前状态
     * @param afterMainStatus  审批后状态
     * @param preProcessId     代办流程id
     * @return 是否添加成功
     */
    SysProcess completeProcess(
            Integer beforeMainStatus,
            Integer afterMainStatus,
            String preProcessId
    );


    /**
     * 审批不通过，待修改流程
     * @param preProcessId             前一个流程Id
     * @param expectObjId              下一个操作人id
     * @param expectObjName            下一个操作人名称
     * @param operationAfterMainStatus 操作后主表状态
     * @return
     */
    SysProcess toModifyProcess(String preProcessId,
                               String expectObjId,
                               String expectObjName,
                               Integer operationAfterMainStatus
    );


    /**
     * 撤回审批流程
     * @param stageCreatorId 阶段id
     * @param mainId         主表id
     * @return 是否添加成功
     */
    Boolean revokeCheck(String stageCreatorId, String mainId);


    /**
     * 根据主表id查询流程（按时间顺序排序）
     * @param mainId 主表Id
     * @return 流程信息
     */
    List<SysProcess> getListByMainId(String mainId);

    /**
     * 获取当前主表id最近的流程
     * @param mainId         主表id
     * @param stageCreatorId 阶段创建人id
     * @return 流程信息
     */
    SysProcess getRecentProcess(String mainId, String stageCreatorId);


    /**
     * 判断申请是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    Boolean checkWithdraw(String id);
}
