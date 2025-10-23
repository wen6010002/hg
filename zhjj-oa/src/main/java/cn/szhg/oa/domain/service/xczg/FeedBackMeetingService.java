package cn.szhg.oa.domain.service.xczg;

import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.xczg.FeedBackMeeting;
import cn.szhg.oa.domain.entity.xczg.request.FeedBackMeetingQueryPageRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 巡察整改反馈会议服务接口
 * @since 2025-09-15
 */
public interface FeedBackMeetingService extends IService<FeedBackMeeting> {
    /**
     * 录入页分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    IPage<FeedBackMeeting> queryPageCreate(FeedBackMeetingQueryPageRequest request);

    /**
     * 审批页分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    IPage<FeedBackMeeting> queryPageApproval(FeedBackMeetingQueryPageRequest request);

    /**
     * 查询页分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    IPage<FeedBackMeeting> queryPageFind(FeedBackMeetingQueryPageRequest request);


    /**
     * 根据主表id获取主表信息
     * @param id 主表
     * @return 主表信息
     */
    FeedBackMeeting queryById(String id);

    /**
     * 根据主表id查询流程信息
     * @param mainId 主表id
     * @return 流程信息
     */
    List<SysProcess> queryProcessById(String mainId);

    /**
     * 根据id删除
     * @param id 主表id
     * @return 是否删除成功
     */
    Boolean deleteById(String id);

    /**
     * 创建只保存会议
     * @param feedBackMeeting 会议信息
     * @return 是否保存成功
     */
    Boolean createOnlySave(FeedBackMeeting feedBackMeeting);

    /**
     * 创建并提交会议
     * @param feedBackMeeting 会议信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    Boolean createAndSubmit(FeedBackMeeting feedBackMeeting, String checkManId, String checkManName, String checkManDeptId);

    /**
     * 修改只保存
     * @param feedBackMeeting 修改后的会议信息
     * @return 是否修改成功
     */
    Boolean updateOnlySave(FeedBackMeeting feedBackMeeting);

    /**
     * 创建并提交会议
     * @param feedBackMeeting 会议信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    Boolean updateAndSubmit(FeedBackMeeting feedBackMeeting, String checkManId, String checkManName, String checkManDeptId);

    /**
     * 科长审批
     * @param feedBackMeeting 审批结果
     * @return 是否成功
     */
    Boolean submitCheck(FeedBackMeeting feedBackMeeting);

    /**
     * 检查是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    Boolean checkWithdraw(String id);

    /**
     * 撤回
     * @param id 主表id
     * @return 是否撤回成功
     */
    Boolean withdrawSubmit(String id);

    void login();
}
