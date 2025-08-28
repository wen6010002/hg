package cn.szhg.infrastructure.clickhouse.mapper;

import cn.szhg.api.customsbusiness.domain.entity.CheckDetailWorkFlow;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CheckFacadeMapper extends BaseMapper<HeadManifestExam> {

    Long selectPersonName();

    List<HeadManifestExam> selectGoodsFollowDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectHitNotCheckDetail(@Param("recordNo") String recordNo);


    List<CheckDetailResponseVo> selectCheckFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectCheckFocusDetail5316(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectModifyDistributionFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    CheckDetailResponseVo selectControlDeleteOrderDetail(@Param("recordNo") String recordNo,@Param("entryId") String entryId);


    Page<CheckDetailWorkFlow> selectDetailWorkflow(Page<CheckDetailRequestDto> page, @Param("recordNo") String recordNo);

    List<CheckDetailResponseVo> selectCheckRecordAbnormalDetail(@Param("recordNo") String recordNo,@Param("entryId") String entryId);

    List<CheckDetailResponseVo> selectFinalClearanceDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);


    PageResponse<CheckDetailGoodsVo> selectDetailGoods(PageResponse<CheckDetailRequestDto> PageResponse, @Param("entryId") String entryId);

    PageResponse<CheckDetailLabVo> selectDetailLab(PageResponse<CheckDetailRequestDto> PageResponse, @Param("entryId") String entryId);

    List<CheckDetailResponseVo> selectTerritorialTimeDetail(@Param("recordNo") String recordNo,@Param("entryId") String entryId);

    List<CheckDetailResponseVo> selectImageCheckFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    PageResponse<CheckDetailEntryWorkFlowVo> selectDetailEntryWorkflow(PageResponse<CheckDetailRequestDto> PageResponse,@Param("entryId") String entryId);

    CheckDetailResponseVo selectPoliticsCheckFocusDetail(@Param("entryId") String entryId);

    List<CheckDetailResponseVo> selectDeclarationHead(@Param("dto") CheckSplashedRequestDto checkRequestDto);

    PageResponse<CheckDetailResponseVo> selectDeclarationBody(PageResponse<CheckSplashedRequestDto> PageResponse, @Param("dto") CheckSplashedRequestDto checkRequestDto);

    PageResponse<CheckSplashedFlowVo> selectWorkFlow(PageResponse<CheckSplashedRequestDto> PageResponse, @Param("dto") CheckSplashedRequestDto checkRequestDto);

    PageResponse<CheckDetailResponseVo> selectDeclarationInstr(PageResponse<CheckSplashedRequestDto> PageResponse, @Param("dto") CheckSplashedRequestDto checkDetailRequestDto);

    List<HeadManifestExam> selectFreightInspection(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<HeadManifestExam> selectFreightInspection5316(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    PageResponse<CheckDetailResponseVo> selectDeclarationExam(PageResponse<CheckSplashedRequestDto> PageResponse, @Param("dto") CheckSplashedRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectChangPending(@Param("dto") CheckSplashedRequestDto checkDetailRequestDto);

    List<HitNotCheckInformation> selectHitNotCheckInformation(@Param("recordNo") String recordNo);

    VirtualVo selectVirtualDate(@Param("entityName") String entityName);


    Page<HeadManifestExam> manCheckDataList(Page<SearchManDetailRequestDto> page, @Param("dto") SearchManDetailRequestDto searchManDetailRequestDto);

    Page<HeadManifestExam> manCheckData(Page<SearchManDetailRequestDto> page, @Param("dto") SearchManDetailRequestDto searchManDetailRequestDto);

    Page<HeadManifestExam> machineCode(Page<SearchMachineDetailRequestDto> page, @Param("dto") SearchMachineDetailRequestDto searchManDetailRequestDto);

    List<ReassignmentVo> selectReassignment(@Param("manifestIdList") List<String> manifestIdList,@Param("entryIdList") List<String> entryIdList);

    List<CheckDetailResponseVo> selectCheckFocusInsApproval5316(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectCheckFocusInsApproval(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<HeadManifestExam> selectFreightImage(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<LicenceSupervisionDataVo> selectLicenceSupervisionData(@Param("licenseNoClean") String licenseNoClean);
}
