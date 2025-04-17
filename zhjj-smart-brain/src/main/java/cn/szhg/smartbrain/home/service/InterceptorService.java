package cn.szhg.smartbrain.home.service;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.home.dto.RequestPathDTO;

import java.lang.String;

/**
 * 拦截器管理
 */
public interface InterceptorService {
  /**
   * check
   *
   * @return  
   */
  ResponseEntity<String> checkRequestPath(RequestPathDTO requestPathDTO);
}
