package cn.szhg.oa.domain.service.zbbs;

import cn.szhg.oa.domain.entity.zbbs.GreatDeploySupervision;
import cn.szhg.oa.domain.entity.zbbs.request.GreatDeploySupervisionPageQueryRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 重大部署监督检查表服务接口
 * @author jinwuang
 * @since 2025-08-28
 */
public interface GreatDeploySupervisionService extends IService<GreatDeploySupervision> {

    /**
     * 分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    IPage<GreatDeploySupervision> queryPage(GreatDeploySupervisionPageQueryRequest request);

    /**
     * 新增重大部署监督检查记录
     * @param greatDeploySupervision 记录信息
     * @return 是否成功
     */
    Boolean addGreatDeploySupervision(GreatDeploySupervision greatDeploySupervision);

    /**
     * 修改重大部署监督检查记录
     * @param greatDeploySupervision 记录信息
     * @return 是否成功
     */
    Boolean updateGreatDeploySupervision(GreatDeploySupervision greatDeploySupervision);

    /**
     * 删除重大部署监督检查记录
     * @param id 记录ID
     * @return 是否成功
     */
    Boolean deleteById(String id);

    /**
     * 提交重大部署监督检查记录
     * @param id 记录ID
     * @return 是否成功
     */
    Boolean submitGreatDeploySupervision(String id);
}