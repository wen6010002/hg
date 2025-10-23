package cn.szhg.oa.domain.service.jdgz;

import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.jdgz.JdgzydLabel;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzCheckRequest;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzydPageRequest;
import cn.szhg.oa.domain.vo.jdgz.JdgzydVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface JdgzKeyPointService extends IService<JdgzydLabel> {

    /**
     * 监督工作要点录入页分页查询
     * @param request 分页请求
     * @return 分页结果
     */
    Page<JdgzydVO> pageQueryCreate(JdgzydPageRequest request);

    /**
     * 监督工作要点审核页分页查询
     * @param request 分页请求
     * @return 分页结果
     */
    Page<JdgzydVO> pageQueryTodo(JdgzydPageRequest request);

    /**
     * 监督工作要点查询页分页查询
     * @param request 分页请求
     * @return 分页结果
     */
    Page<JdgzydVO> pageQuerySummary(JdgzydPageRequest request);

    /**
     * 根据id查询主表信息
     * @param id 主表id
     * @return 主表信息
     */
    JdgzydVO queryById(String id);

    /**
     * 根据id查询流程信息
     * @param mainId 主表id
     * @return 流程信息
     */
    List<SysProcess> queryProcessById(String mainId);

    /**
     * 根据id删除
     * @param id 主表信息
     * @return 是否删除成功
     */
    Boolean deleteById(String id);

    /**
     * 创建只保存
     * @param jdgzydLabel 主表信息
     * @return 是否保存成功
     */
    Boolean createOnlySave(JdgzydLabel jdgzydLabel);

    /**
     * 创建并提交
     * @param jdgzydLabel 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人名称
     * @param checkManDeptId 审批人部门
     * @return 是否提交成功
     */
    Boolean createAndSubmit(JdgzydLabel jdgzydLabel, String checkManId, String checkManName, String checkManDeptId);

    /**
     * 修改并保存
     * @param jdgzydLabel 主表信息
     * @return 是否提交成功
     */
    Boolean updateOnlySave(JdgzydLabel jdgzydLabel);

    /**
     * 修改并提交
     * @param jdgzydLabel 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人名称
     * @param checkManDeptId 审批人部门
     * @return 是否提交成功
     */
    Boolean updateAndSubmit(JdgzydLabel jdgzydLabel, String checkManId, String checkManName, String checkManDeptId);

    /**
     * 科长审批
     * @param request 审批信息
     * @return 是否审批成功
     */
    Boolean submitCheck(JdgzCheckRequest request);

    /**
     * 判断是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    Boolean checkWithdraw(String id);

    /**
     * 撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    Boolean withdrawSubmit(String id);
}
