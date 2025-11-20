package cn.szhg.oa.domain.service.jdgz;

import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.jdgz.PoliticalSupervise;
import cn.szhg.oa.domain.entity.jdgz.SuperviseWorkLog;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzCheckRequest;
import cn.szhg.oa.domain.entity.jdgz.request.ZzjdFeedbackRequest;
import cn.szhg.oa.domain.entity.jdgz.request.ZzjdPageRequest;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface PoliticalSuperviseService extends IService<PoliticalSupervise> {

    /**
     * 填报页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    Page<PoliticalSupervise> pageQueryCreate(ZzjdPageRequest request);

    /**
     * 审批页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    Page<PoliticalSupervise> pageQueryTodo(ZzjdPageRequest request);

    /**
     * 汇总页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    Page<PoliticalSupervise> pageQuerySummary(ZzjdPageRequest request);

    /**
     * 根据id查询
     * @param id 主表id
     * @return 主表信息
     */
    PoliticalSupervise queryById(String id);

    /**
     * 根据主表id查询流程信息
     * @param id 主表id
     * @return 流程信息
     */
    List<SysProcess> queryProcessById(String id);

    /**
     * 根据id删除
     * @param id 主表id
     * @return 是否删除成功
     */
    Boolean deleteById(String id);

    /**
     * 创建只保存
     * @param politicalSupervise 主表信息
     * @return 是否保存成功
     */
    Boolean createOnlySave(PoliticalSupervise politicalSupervise);

    /**
     * 创建并提交
     * @param politicalSupervise 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    Boolean createAndSubmit(PoliticalSupervise politicalSupervise, String checkManId, String checkManName, String checkManDeptId);

    /**
     * 修改并保存
     * @param politicalSupervise 主表信息
     * @return 是否保存成功
     */
    Boolean updateOnlySave(PoliticalSupervise politicalSupervise);

    /**
     * 修改并提交
     * @param politicalSupervise 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    Boolean updateAndSubmit(PoliticalSupervise politicalSupervise, String checkManId, String checkManName, String checkManDeptId);

    /**
     * 审批
     * @param request 审批信息
     * @return 是否成功
     */
    Boolean check(JdgzCheckRequest request);

    /**
     * 反馈
     * @param feedbackRequest 反馈信息
     * @return 是否成功
     */
    Boolean feedback(ZzjdFeedbackRequest feedbackRequest);

    /**
     * 反馈审批
     * @param request 审批信息
     * @return 是否成功
     */
    Boolean feedbackCheck(JdgzCheckRequest request);

    /**
     * 判断申请是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    Boolean checkWithdraw(String id);

    /**
     * 撤回申请
     * @param id 主表id
     * @return 是否撤回成功
     */
    Boolean withdrawSubmit(String id);
}
