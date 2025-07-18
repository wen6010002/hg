package cn.szhg.smartbrain.modeling.entity.utils;

import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.GoodsCategoryVo;
import cn.szhg.smartbrain.modeling.entity.UserInfoEntity;
import cn.szhg.smartbrain.modeling.service.ImageFocusService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserMapUtil {

    /**
     * 将 List<User> 转换为 Map<String, String>，键是 User 的 code，值是 User 的 name
     * @param users 用户列表
     * @ return换后的 Map
     */
    @Autowired
    private ImageFocusService imageFocusService;
    private static final Map<String, String> USER_MAPPING = new HashMap<>();

    @PostConstruct
    public void init() {
        List<UserInfoEntity> users = imageFocusService.selectUserInfo();
        for (UserInfoEntity user : users) {
            USER_MAPPING.put(user.getUserName(), user.getRealName());
        }
    }

    /**
     * 根据输入的 code 获取对应的 name
     *
     * @param code 输入的 code
     * @return name，如果不存在则返回 null
     */
    public static String getMappingValue(String code) {
        return code+"-"+USER_MAPPING.get(code);
    }
}
