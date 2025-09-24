package cn.szhg.smartbrain.performance.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.vo.ModelCluesVO;
import cn.szhg.smartbrain.performance.vo.ModelTableVO;
import cn.szhg.smartbrain.performance.vo.ModelWorkVO;
import cn.szhg.smartbrain.performance.vo.OperateRecordVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ModelCluesMapper {
    List<ModelWorkVO> getWorkingData(@Param("dto") ModelCluesDto modelCluesDto,@Param("currentTime") LocalDateTime currentTime);


    List<ModelCluesVO> getAllCustomsClues(@Param("tableName") String tableName);

    List<ModelTableVO> getTableNames(@Param("dto") ModelCluesDto modelCluesDto);

    Long getTotalCount(@Param("tableName") String tableName,@Param("currentTime") LocalDateTime currentTime);

    Long getCountByStatus(@Param("tableName") String tableName,@Param("currentTime") LocalDateTime currentTime, @Param("status") Integer status);

    List<OperateRecordVo> getPersonalInformation(@Param("userCode") String username);
}
