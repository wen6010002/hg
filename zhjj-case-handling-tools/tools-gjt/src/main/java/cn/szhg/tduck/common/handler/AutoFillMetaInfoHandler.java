package cn.szhg.tduck.common.handler;

import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.entity.BaseEntity;
import cn.szhg.tduck.common.entity.SysBaseEntity;
import cn.szhg.tduck.common.entity.SysRelationBaseEntity;
import cn.szhg.tduck.common.util.SecurityUtils;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author smalljop
 * mybatis 自动填充插件
 * @link https://baomidou.com/guide/typehandler.html
 */
@Slf4j
@Component
public class AutoFillMetaInfoHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        this.setFieldValByName(BaseEntity.Fields.createTime, LocalDateTime.now(), metaObject);
        //this.setFieldValByName(BaseEntity.Fields.updateTime, LocalDateTime.now(), metaObject);
        this.setFieldValByName(SysBaseEntity.Fields.createBy, SecurityUtils.getUserId(), metaObject);
        //this.setFieldValByName(SysBaseEntity.Fields.updateBy, SecurityUtils.getUserId(),metaObject);
        this.setFieldValByName(SysRelationBaseEntity.Fields.createBy, SecurityUtils.getUserId(), metaObject);
        //this.setFieldValByName(SysRelationBaseEntity.Fields.updateBy, SecurityUtils.getUserId(), metaObject);
        this.setFieldValByName(SysBaseEntity.Fields.delFlag, CommonConstants.FLAG_NO, metaObject);
        //this.setFieldValByName(SysBaseEntity.Fields.version, CommonConstants.VERSION_INIT, metaObject);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
//        this.setFieldValByName(BaseEntity.Fields.updateTime, LocalDateTime.now(), metaObject);
//        this.setFieldValByName(SysBaseEntity.Fields.updateBy, SecurityUtils.getUserIdNotEx(), metaObject);
//        this.setFieldValByName(SysRelationBaseEntity.Fields.updateBy, SecurityUtils.getUserIdNotEx(), metaObject);
    }
}
