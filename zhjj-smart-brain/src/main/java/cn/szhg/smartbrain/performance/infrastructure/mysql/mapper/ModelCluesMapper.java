package cn.szhg.smartbrain.performance.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.dto.NotificationDto;
import cn.szhg.smartbrain.performance.vo.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ModelCluesMapper {
    List<ModelWorkVO> getWorkingData(@Param("dto") ModelCluesDto modelCluesDto,@Param("currentTime") LocalDateTime currentTime);


    List<ModelCluesVO> getAllCustomsClues(@Param("tableName") String tableName);

    List<ModelTableVO> getTableNames(@Param("dto") ModelCluesDto modelCluesDto);

    Long getTotalCount(@Param("tableName") String tableName,@Param("currentTime") LocalDateTime currentTime, @Param("customsCodeList")List<String> customsCodeList);

    Long getCountByStatus(@Param("tableName") String tableName,@Param("currentTime") LocalDateTime currentTime, @Param("status") Integer status, @Param("customsCodeList")List<String> customsCodeList);

    List<OperateRecordVo> getPersonalCompleteInfo(@Param("userCode") String username);

    PersonalCluesVo getCluesInfo(@Param("tableName")String tableName,@Param("dto") ModelCluesDto modelCluesDto, @Param("customsCodeList")List<String> customsCodeList);

    void addAbnormalClues(@Param("dto") NotificationDto notificationDto, @Param("userName") String userName);
}
