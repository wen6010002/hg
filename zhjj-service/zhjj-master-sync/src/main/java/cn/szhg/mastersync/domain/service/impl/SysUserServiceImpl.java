package cn.szhg.mastersync.domain.service.impl;

import cn.szhg.mastersync.domain.entity.master.SysUser;
import cn.szhg.mastersync.infrastructure.mysql.mapper.SysUserMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.szhg.mastersync.domain.service.SysUserService;
import org.springframework.stereotype.Service;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Service实现
* @createDate 2025-04-08 23:52:33
*/
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
    implements SysUserService{

}




