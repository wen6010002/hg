package cn.szhg.oa.domain.service.xczg;


import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.xczg.Examine;
import cn.szhg.oa.domain.entity.xczg.request.ExamineCheckRequest;
import cn.szhg.oa.domain.entity.xczg.request.ExaminePageRequest;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 巡察整改-整改服务接口
 * @since 2025-09-15
 */
public interface ExamineService extends IService<Examine> {

    /**
     * 整改方案录入页分页查询
     * @param pageRequest 请求条件
     * @return 分页结果
     */
    Page<Examine> pageCreate(ExaminePageRequest pageRequest);

    /**
     * 整改方案审批页分页查询
     * @param pageRequest 请求条件
     * @return 分页结果
     */
    Page<Examine> pageCheck(ExaminePageRequest pageRequest);

    /**
     * 整改方案查询也分页查询
     * @param pageRequest 请求条件
     * @return 分页查询
     */
    Page<Examine> pageFind(ExaminePageRequest pageRequest);

    /**
     * 根据主表查询方案信息
     * @param id 主表id
     * @return 方案信息
     */
    Examine queryById(String id);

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
     * 创建只保存
     * @param examine 保存信息
     * @return 是否保存成功
     */
    Boolean createOnlySave(Examine examine);

    /**
     * 创建并提交
     * @param examine 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    Boolean createAndSubmit(Examine examine, String checkManId, String checkManName, String checkManDeptId);

    /**
     * 修改只保存
     * @param examine 保存信息
     * @return 是否修改成功
     */
    Boolean updateAndSave(Examine examine);

    /**
     * 修改并提交
     * @param examine 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    Boolean updateAndSubmit(Examine examine, String checkManId, String checkManName, String checkManDeptId);


    /**
     * 科长/关领导审批
     * @param request 审批信息
     * @return 是否提交成功
     */
    Boolean submitCheck(ExamineCheckRequest request);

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

    /**
     * 监督部门审批
     * @param examineCheckRequest 审批请求
     * @return 是否成功
     */
    Boolean supervisoryApproval(ExamineCheckRequest examineCheckRequest);

    /**
     * 监督部门审批时，获取前一个人的意见
     * @param mainId 主表id
     * @return 流程信息
     */
    SysProcess getPreOpinion(String mainId);

}
