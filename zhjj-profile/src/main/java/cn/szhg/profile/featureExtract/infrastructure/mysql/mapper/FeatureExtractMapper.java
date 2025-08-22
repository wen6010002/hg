package cn.szhg.profile.featureExtract.infrastructure.mysql.mapper;

import cn.szhg.profile.featureExtract.domain.dto.*;
import cn.szhg.profile.featureExtract.domain.entity.InspectionRequest;
import cn.szhg.profile.featureExtract.domain.entity.ExamQueryParams;
import cn.szhg.profile.featureExtract.domain.entity.ExamReportResult;
import cn.szhg.profile.featureExtract.domain.entity.InspectionRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface FeatureExtractMapper extends BaseMapper<InspectionRecord> {
    List<String> selectPersonCodes(@Param("personType") String personType, @Param("prompt") String prompt);

    List<String> selectDistinctProcEr(@Param("prompt") String prompt);

    List<String> selectByPersonType(@Param("column") String column, @Param("prompt") String prompt);

    List<String> selectCustomsByPrompt(@Param("prompt") String prompt);

    List<DeptSuggestionDto> selectDeptSuggestions(@Param("prompt") String prompt,
                                                  @Param("personType") String personType);

    List<ExamReportResult> selectExamRecords(@Param("query") ExamQueryParams query);
    /**
     * 自定义复杂查询：查验数据
     */
    List<InspectionDataDTO> selectInspectionData(@Param("params") InspectionRequest params);
    List<ExaminationDataDTO> getReviewData(@Param("dto") InspectionRequest dto);
    List<CheckDataDTO> getCheckData(@Param("dto")InspectionRequest dto);

    List<String> getEntryIds(@Param("request")InspectionRequest request);

    List<MainAndGoodsDTO> getMainAndGoods(@Param("request")InspectionRequest request);

    List<AuditCapabilityDataDTO> getAuditCapabilityData(@Param("request")InspectionRequest request);

    List<ImageAuditDataDTO> getImageAuditData(@Param("request")InspectionRequest request);

    @Select("<script> " +
            "SELECT entry_id, ${xField} AS xField, ${yField} AS yField, ${zField} AS zField " +
            "FROM risk_data WHERE entry_id IN " +
            "<foreach item='id' collection='entryIds' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    List<Map<String, Object>> getExtraFields(
            @Param("entryIds") List<String> entryIds,
            @Param("xField") String xField,
            @Param("yField") String yField,
            @Param("zField") String zField
    );
}
