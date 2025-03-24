package cn.szhg.schedule.grant.infrastructure.mysql.mapper;

import cn.szhg.schedule.grant.domain.dto.DeptIdAndUserId;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;


public interface UserDeptMapper extends BaseMapper<DeptIdAndUserId> {


    // 查询"部门名字带派驻组"的 部门id 及 用户id
    List<DeptIdAndUserId> selectUserIdByPaiZhuZu();

    // 根据 userId 查 custom_code
    List<String> updateCustomCodeByUserId(String customCode, List<String> userIds);

    Boolean insertGrant(String s, List<String> userIds);


    List<String> selectXinXiShuJuJianDuKe();

    List<DeptIdAndUserId> selectpaiZhuKe();
}
