package cn.szhg.smartbrain.home.service;

import cn.szhg.base.result.ResponseEntity;

import java.lang.Boolean;
import java.lang.String;

/**
 * 登录管理
 *
 * @author bwx
 * @date 2025-04-15 14:25:18
 */
public interface LoginService  {
  /**
   * validateToken
   *
   * @param token 
   * @return  
   */
  ResponseEntity<String> loginToken(String token);
}
