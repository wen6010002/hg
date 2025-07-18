package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class ActiveListByCodeImpl implements ActiveListByCodeUtils {

    /**根据状态码返回不同的状态*/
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
}
