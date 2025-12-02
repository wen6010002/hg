package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.ModelInfoWithMenuId;
import cn.szhg.base.response.MultiResponse;

/**
 * 模型信息（数据权限）接口
 *
 * @author 30597
 * @since 2025-04-14 14:25
 */
public interface ModelInfoFacadeService {


    /**
     * 查询所有的模型信息及关联的菜单ID
     * <p>
     * 用于数据权限配置场景，获取系统中所有业务模型的基础信息以及关联的菜单ID，
     * 便于在权限管理时为角色或用户配置数据权限范围。
     * </p>
     *
     * @return 包含模型信息和菜单ID的响应对象
     *         返回结果包含模型名称、表名、菜单ID等信息
     * @apiNote 该接口用于权限管理模块的数据权限配置功能
     * @since 2025-04-14
     */
    MultiResponse<ModelInfoWithMenuId> selectModelInfoWithMenuId();

    /**
     * 获取所有模型对应的数据库表名列表
     * <p>
     * 返回系统中所有业务模型对应的数据库表名，
     * 用于动态查询、数据权限过滤等场景。
     * </p>
     *
     * @return 包含所有模型表名的响应对象
     *         返回结果为表名字符串列表，例如：["sys_user", "sys_dept", ...]
     * @apiNote 该接口通常用于构建动态SQL或数据权限过滤条件
     * @since 2025-04-14
     */
    MultiResponse<String> getModelTableNameList();
}
