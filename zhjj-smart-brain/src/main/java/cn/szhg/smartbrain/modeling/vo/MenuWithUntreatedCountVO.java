package cn.szhg.smartbrain.modeling.vo;

import cn.szhg.api.admin.response.data.MenuInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.beans.BeanUtils;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-26 14:38
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MenuWithUntreatedCountVO extends MenuInfo {
    /**
     * 模型未处理数量
     */
    private Integer untreatedCount;

    private List<MenuWithUntreatedCountVO> childMenu;


    public static MenuWithUntreatedCountVO from(MenuInfo menuInfo, Integer untreatedCount) {
        if (menuInfo == null) {
            return null;
        }
        MenuWithUntreatedCountVO vo = new MenuWithUntreatedCountVO();
        BeanUtils.copyProperties(menuInfo, vo, "childMenu", "untreatedCount");
        vo.setUntreatedCount(untreatedCount);
        return vo;
    }
}
