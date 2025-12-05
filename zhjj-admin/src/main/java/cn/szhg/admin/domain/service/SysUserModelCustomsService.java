package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysUserModelCustoms;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_user_model_custom】的数据库操作Service
* @createDate 2025-05-26 13:08:48
*/
public interface SysUserModelCustomsService extends IService<SysUserModelCustoms> {
    List<String> getUserModelCustomsIdsByUserId(String userId);
}
