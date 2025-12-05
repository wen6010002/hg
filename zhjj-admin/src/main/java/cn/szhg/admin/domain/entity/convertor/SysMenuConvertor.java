package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.base.entity.TreeNode;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:48
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysMenuConvertor {
    SysMenuConvertor INSTANCE = Mappers.getMapper(SysMenuConvertor.class);

    MenuInfo mapToVo(SysMenu sysMenu);

    SysMenu mapToEntity(MenuInfo menuInfo);

    /**
     * 转换为VO
     *
     * @param request
     * @return
     */
    public List<MenuInfo> mapToVo(List<SysMenu> request);

    List<TreeNode> mapToTreeNode(List<SysMenu> records);
}
