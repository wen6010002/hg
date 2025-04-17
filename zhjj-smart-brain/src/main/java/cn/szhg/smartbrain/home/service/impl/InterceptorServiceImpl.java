package cn.szhg.smartbrain.home.service.impl;


import java.lang.Override;
import java.lang.String;
import java.util.List;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.home.dto.RequestPathDTO;
import cn.szhg.smartbrain.home.entity.enums.RequestTokenStatus;
import cn.szhg.smartbrain.home.service.InterceptorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


/**
 * 拦截器管理的实现
 *
 * @author bwx
 * @date 2025-04-15 14:25:18
 */
@Service
@Slf4j
public class InterceptorServiceImpl implements InterceptorService {

//    @Value("${white.list.paths}")
    private List<String> whiteList;



    @Override
    public ResponseEntity<String> checkRequestPath(RequestPathDTO requestPathDTO) {
        try {
            String requestPath = requestPathDTO.getRequestPath();
            if (whiteList.contains(requestPath)) {
                return ResponseEntity.ok(RequestTokenStatus.AUTHORIZED.getDescription());
            } else {
                return ResponseEntity.error(HttpStatus.HTTP_VERSION_NOT_SUPPORTED,RequestTokenStatus.UNAUTHORIZED.getDescription());
            }
        } catch (NullPointerException e) {
            log.error("请求路径为空：{}", e.getMessage());
            return  ResponseEntity.error(HttpStatus.BAD_REQUEST, RequestTokenStatus.EMPTY_REQUEST_PATH.getDescription());
        } catch (Exception e) {
            log.error("检查请求路径失败：{}", e.getMessage());
            return ResponseEntity.error(HttpStatus.INTERNAL_SERVER_ERROR, RequestTokenStatus.SYSTEM_ERROR.getDescription());
        }
    }
}
