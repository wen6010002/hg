package cn.szhg.oa.domain.service.dflj;

import cn.szhg.oa.domain.entity.dflj.DfMain;
import cn.szhg.oa.domain.entity.dflj.request.DfljCheckRequest;
import cn.szhg.oa.domain.entity.dflj.request.DfljPageQueryRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.transaction.annotation.Transactional;

/**
 * dflj主表业务接口
 *
 * @author jin
 */
public interface DfMainService extends IService<DfMain> {

    /**
     * 新增主表及人员信息
     *
     * @param dfMain 主表及人员信息
     * @return 是否成功
     */
    @Transactional(rollbackFor = Exception.class)
    Boolean saveInfo(DfMain dfMain);

    /**
     * 根据ID查询详情（含人员）
     *
     * @param id 主表ID
     * @return 主表及人员信息
     */
    DfMain getInfoById(String id);

    /**
     * 分页查询
     *
     * @param request 查询参数
     * @return 分页结果
     */
    IPage<DfMain> queryPage(DfljPageQueryRequest request);

    /**
     * 更新主表及人员信息（全量更新，先删后插）
     * @param dfMain 更新数据
     * @return 是否成功
     */
    @Transactional(rollbackFor = Exception.class)
    Boolean updateInfo(DfMain dfMain);

    /**
     * 逻辑删除主表及关联人员（软删除）
     * @param id 主表ID
     *
     * @return 是否成功
     */
    @Transactional(rollbackFor = Exception.class)
    Boolean deleteInfo(String id);

    /**
     * 提交
     *
     * @param id 主表ID
     * @return 是否提交成功
     */
    Boolean submitInfo(String id, String checkManDeptId);

    /**
     * 审批
     *
     * @param request request
     * @return 是否提交成功
     */
    Boolean submitCheck(DfljCheckRequest request);
}