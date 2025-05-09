package cn.szhg.schedule.dttnotice.infrastructure.mysql.mapper;

import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {

    List<Map<String,String>> SelectNotify();


    void UpdateNotify(String update_by);

    void UpdateNotifyTwo(String update_by);

    List<Map<String, String>> PrepareNotice(@Param("model_code") String model_code,
                                            @Param("customs_code") String customs_code);


    List<String>SelectUserIdByStatus();

    List<Map<String,String>>  SelectUserListById(@Param("list") List<String> userNeedNoticeList);

//    List<Map<String,String>> queryXinxiShuJuJianDuKePeople();
}
