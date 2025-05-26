package cn.szhg.smartbrain.home.service.impl;

import java.lang.Override;
import java.lang.String;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.home.entity.UserEntity;
import cn.szhg.smartbrain.home.entity.enums.RequestTokenStatus;
import cn.szhg.smartbrain.home.infrastructure.mysql.mapper.UserTokenMapper;

import cn.szhg.smartbrain.home.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


/**
 * 登录管理的实现
 */
@Service
@Slf4j
public class LoginServiceImpl implements LoginService {

  @Autowired
  private UserTokenMapper userTokenMapper;


  @Override
  public String loginToken(String token) {
      log.info("当前关号：{}", token);
      /**
       * 关号校验
       */
      if (token == null || token.length() != 7) {
          log.warn("无效的关号，关号长度必须为7位: {}", token);
          throw new IllegalArgumentException(RequestTokenStatus.INVALID_TOKEN_FORMAT.getDescription()) ;
      }
      try {
        UserEntity userEntity = userTokenMapper.selectOne(token);
        if (userEntity != null) {
            return RequestTokenStatus.LOGIN_SUCCEEDED.getDescription();
            } else {
            throw new RuntimeException(RequestTokenStatus.LOGIN_FAILED.getDescription());
        }
      }catch (Exception e) {
        log.error("登录失败：{}", e.getMessage());
        throw new RuntimeException(RequestTokenStatus.SYSTEM_ERROR.getDescription());
    }
  }
}

