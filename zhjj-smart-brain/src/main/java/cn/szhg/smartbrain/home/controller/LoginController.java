package cn.szhg.smartbrain.home.controller;


import java.lang.String;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.home.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录管理
 *
 * @author bwx
 * @date 2025-04-15 14:25:18
 */
@RequestMapping("login")
@RestController
public class LoginController {
  @Autowired
  private LoginService loginService;

  /**
   * 登录
   *
   * @param token 
   * @return  
   */
  @GetMapping("/token")
  public ResponseEntity<ResponseEntity<String>> loginToken(@RequestParam("token") String token) {
    return ResponseEntity.ok(loginService.loginToken(token));
  }
}
