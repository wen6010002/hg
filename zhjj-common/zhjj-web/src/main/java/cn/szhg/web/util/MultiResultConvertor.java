package cn.szhg.web.util;

import cn.szhg.base.response.PageResponse;
import cn.szhg.web.vo.MultiResult;

import static cn.szhg.base.response.ResponseCode.SUCCESS;

/**
 * @author szdx Hollis
 */
public class MultiResultConvertor {

    public static <T> MultiResult<T> convert(PageResponse<T> pageResponse) {
        MultiResult<T> multiResult = new MultiResult<T>(true, SUCCESS.name(), SUCCESS.name(), pageResponse.getDatas(), pageResponse.getTotal(), pageResponse.getCurrentPage(), pageResponse.getPageSize());
        return multiResult;
    }
}
