package cn.szhg.smartbrain.modeling.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelPublicMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class ActiveListByCodeImpl implements ActiveListByCodeUtils {

    private final ModelPublicMapper modelPublicMapper;

    public List<String> getActiveListByCode(Integer activeCode) {
        if (HandelStatus.COMPLETELY_UNPROCESSED.getCode().equals(activeCode)) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            return CustomsConstants.getUnActiveList();
        } else if (HandelStatus.ALL_PROCESSED.getCode().equals(activeCode)) {
            // 当 active 为 -2 时，设置为 1, 3
            return CustomsConstants.getReActiveList();
        }
        return Collections.emptyList();
    }

    @Override
    public List<String> getCustomsAuth() {
        /* 获取当前登录用户信息*/
//        String userId = (String) StpUtil.getLoginId();
        // TODO: 2025/8/7 临时开发
        String userId = "1912039934597513221";
//        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
//        List<String> customsCode = modelPublicMapper.selectCustomsCode(userId);
        List<String> customsCode = List.of("5300");
//        if (CollUtil.isEmpty(customsCode)) {
//            log.error("当前用户[" + user.getUsername() + "]没有相关数据权限，请联系管理员。");
//            throw new RuntimeException("当前用户[" + user.getUsername() + "]没有相关数据权限，请联系管理员。");
//        }
        if (CollUtil.contains(customsCode,"5300")){
            return CustomsConstants.getCustomsCodeList();
        }
        return customsCode;
    }
}
