package cn.szhg.tduck.framework.accout_auth.service.impl;

import cn.szhg.tduck.framework.accout_auth.entity.UserAuthorizeEntity;
import cn.szhg.tduck.framework.accout_auth.entity.enums.AuthTypeEnum;
import cn.szhg.tduck.framework.accout_auth.mapper.UserAuthorizeMapper;
import cn.szhg.tduck.framework.accout_auth.service.UserAuthorizeService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

/**
 * 第三方用户授权信息Service业务层处理
 *
 * @author tduck-gen
 * @date 2023-03-07 11:33:31
 */
@Service
public class UserAuthorizeServiceImpl extends ServiceImpl<UserAuthorizeMapper, UserAuthorizeEntity> implements UserAuthorizeService {


    @Override
    public UserAuthorizeEntity getByTypeAndId(AuthTypeEnum type, String openId) {
        return this.getOne(Wrappers.<UserAuthorizeEntity>lambdaQuery().eq(UserAuthorizeEntity::getOpenId, openId)
                .eq(UserAuthorizeEntity::getType, type));
    }

//    @Override
//    public UserAuthorizeEntity getByTypeAndUserId(AuthTypeEnum type, String userId) {
//        return this.getOne(Wrappers.<UserAuthorizeEntity>lambdaQuery()
//                .eq(UserAuthorizeEntity::getUserId, userId)
//                .eq(UserAuthorizeEntity::getType, type));
//    }
}
