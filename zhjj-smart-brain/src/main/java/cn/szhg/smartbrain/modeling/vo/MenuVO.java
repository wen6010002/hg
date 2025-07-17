package cn.szhg.smartbrain.modeling.vo;

import cn.szhg.api.admin.response.data.MenuInfo;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-26 14:38
 */
@Data
public class MenuVO implements Serializable {

    /**
     * 菜单id
     */
    private String id;

    /**
     * 菜单类型
     *
     * @see cn.szhg.api.admin.constant.MenuTypeEnum
     */
    private String type;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 请求地址
     */
    private String url;

    /**
     * 父id
     */
    private String parentId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否显示
     */
    private Integer isShow;

    /**
     * 路由
     */
    private String component;

    private String infoId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 模型未处理数量
     */
    private Integer untreatedCount;

    /**
     * 模型编码
     */
    private String modelCode;

    private List<MenuVO> childMenu;


    public static MenuVO from(MenuInfo menuInfo, Integer untreatedCount, String modelCode) {
        if (menuInfo == null) {
            return null;
        }
        MenuVO vo = new MenuVO();
        vo.setId(menuInfo.getId());
        vo.setType(menuInfo.getType());
        vo.setName(menuInfo.getName());
        vo.setUrl(menuInfo.getUrl());
        vo.setParentId(menuInfo.getParentId());
        vo.setSort(menuInfo.getSort());
        vo.setIsShow(menuInfo.getIsShow());
        vo.setComponent(menuInfo.getComponent());
        vo.setInfoId(menuInfo.getInfoId());
        vo.setCreateTime(menuInfo.getCreateTime());
        vo.setUntreatedCount(untreatedCount);
        vo.setModelCode(modelCode);
        return vo;
    }
}
