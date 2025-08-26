package cn.szhg.grantScheludeOld.infrastructure.mysql.mapper;

import cn.szhg.grantScheludeOld.domain.entity.SysDept;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;


public interface SysDeptMapper extends BaseMapper<SysDept> {
    List<String> getPaiZhuJiJianZuDeptIds();

    List<String> getJiweiShujiDeptIds();
}




