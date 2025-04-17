package cn.szhg.smartbrain.home.controller;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.home.service.InterceptorService;
import cn.szhg.smartbrain.home.dto.RequestPathDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 拦截器管理
 *
 * @author bwx
 * @date 2025-04-15 14:25:18
 */

@RequestMapping("interceptor")
@RestController
public class InterceptorController {
  @Autowired
  private InterceptorService interceptorService;

  /**
   * check
   *
   * @return  
   */
  @GetMapping("/check")
  public ResponseEntity<?> checkRequestPath(RequestPathDTO requestPathDTO) {
    return  ResponseEntity.ok(interceptorService.checkRequestPath(requestPathDTO));
  }
}
