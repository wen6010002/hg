package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.base.response.MultiResponse;
/**
 * 用户自定义模型关联服务接口
 * <p>
 * 管理用户与自定义业务模型的关联关系。
 * 用于数据权限场景，允许为用户配置特定业务模型的数据访问范围。
 * 例如：限定用户只能查看特定海关、特定部门的业务数据。
 * </p>
 *
 * @author 30597
 * @since 2025-04-30 15:20
 */
public interface SysUserModelCustomsFacadeService {

    /**
     * 根据用户ID获取该用户关联的所有自定义模型配置信息
     * <p>
     * 查询用户在各个业务模型上的数据权限配置。
     * 自定义模型包括：部门模型、海关模型、关区模型等业务实体。
     * 返回的配置信息用于构建数据权限过滤条件。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @return 包含用户自定义模型配置信息的响应对象
     *         返回用户在各个模型上的数据权限范围配置
     * @apiNote 用于数据权限过滤、动态SQL构建等场景
     * @see ModelInfoFacadeService#selectModelInfoWithMenuId() 查询系统中的所有模型
     * @since 2025-04-30
     */
    MultiResponse<UserModelCustomInfo> getUserModelCustomsInfosByUserId(String userId);

}
