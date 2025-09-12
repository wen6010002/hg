package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.*;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.constants.EntityTypeConstants;
import cn.szhg.infrastructure.clickhouse.mapper.CheckFacadeMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * clickhouse查验通用查询
 */
@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class CheckFacadeServiceImpl implements CheckFacadeService {


    private  final CheckFacadeMapper checkFacadeMapper;
    @Override
    public Long selectPersonName() {
        return checkFacadeMapper.selectPersonName();
    }

    @Override
    public List<HeadManifestExam> selectFreightInspection(CheckDetailRequestDto checkDetailRequestDto) {
        if(EntityTypeConstants.getEntityTypeList().contains(checkDetailRequestDto.getEntityName())){
            return checkFacadeMapper.selectFreightInspection5316(checkDetailRequestDto);
        }
        else{
            return checkFacadeMapper.selectFreightInspection(checkDetailRequestDto);
        }
    }

    @Override
    public List<HeadManifestExam> selectFreightImage(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectFreightImage(checkDetailRequestDto);
    }

    @Override
    public List<CheckDetailResponseVo> selectCheckFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto) {
        if(EntityTypeConstants.getEntityTypeList().contains(checkDetailRequestDto.getEntityName())){
            return checkFacadeMapper.selectCheckFocusInsApproval5316(checkDetailRequestDto);
        }
        else{
            return checkFacadeMapper.selectCheckFocusInsApproval(checkDetailRequestDto);
        }
    }

    @Override
    public List<HeadManifestExam> selectGoodsFollowDetail(CheckDetailRequestDto checkDetailRequestDto) {
       return checkFacadeMapper.selectGoodsFollowDetail(checkDetailRequestDto);
    }


    @Override
    public List<CheckDetailResponseVo> selectHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectHitNotCheckDetail(checkDetailRequestDto.getRecordNo());
    }

    @Override
    public List<HitNotCheckInformation> selectHitNotCheckInformation(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectHitNotCheckInformation(checkDetailRequestDto.getRecordNo());
    }

    @Override
    public List<CheckDetailResponseVo> selectCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        if(EntityTypeConstants.getEntityTypeList().contains(checkDetailRequestDto.getEntityName())){
            return checkFacadeMapper.selectCheckFocusDetail5316(checkDetailRequestDto);
        }
        else{
            return checkFacadeMapper.selectCheckFocusDetail(checkDetailRequestDto);
        }
    }

    @Override
    public List<CheckDetailResponseVo> selectImageCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectImageCheckFocusDetail(checkDetailRequestDto);
    }

    @Override
    public CheckDetailResponseVo selectPoliticsCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectPoliticsCheckFocusDetail(checkDetailRequestDto.getEntryId());
    }

    @Override
    public List<CheckDetailResponseVo> selectModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectModifyDistributionFocusDetail(checkDetailRequestDto);
    }

    @Override
    public CheckDetailResponseVo selectControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectControlDeleteOrderDetail(checkDetailRequestDto.getRecordNo(),checkDetailRequestDto.getEntryId());
    }

    @Override
    public PageResponse<CheckDetailWorkFlowVo> selectDetailWorkflow(CheckDetailRequestDto checkDetailRequestDto) {
        Page<CheckDetailRequestDto> page = new Page<>(checkDetailRequestDto.getCurrentPage(), checkDetailRequestDto.getPageSize());
        Page<CheckDetailWorkFlow> checkDetailWorkFlowPage = checkFacadeMapper.selectDetailWorkflow(page,checkDetailRequestDto.getRecordNo());
        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckWorkFlowToVo(checkDetailWorkFlowPage.getRecords()),
                (int) checkDetailWorkFlowPage.getTotal(),
                checkDetailRequestDto.getPageSize(),
                checkDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<CheckDetailEntryWorkFlowVo> selectDetailEntryWorkflow(CheckDetailRequestDto checkDetailRequestDto) {
        Page<CheckDetailRequestDto> page = new Page<>(checkDetailRequestDto.getCurrentPage(), checkDetailRequestDto.getPageSize());
        Page<CheckDetailEntryWorkFlow> checkDetailEntryWorkFlowVoPage = checkFacadeMapper.selectDetailEntryWorkflow(page,checkDetailRequestDto.getRecordNo());
        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckDetailEntryWorkToVo(checkDetailEntryWorkFlowVoPage.getRecords()),
                (int) checkDetailEntryWorkFlowVoPage.getTotal(),
                checkDetailRequestDto.getPageSize(),
                checkDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public List<CheckDetailResponseVo> selectCheckRecordAbnormalDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectCheckRecordAbnormalDetail(checkDetailRequestDto.getRecordNo(),checkDetailRequestDto.getEntryId());
    }

    @Override
    public List<CheckDetailResponseVo> selectFinalClearanceDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectFinalClearanceDetail(checkDetailRequestDto);
    }

    @Override
    public PageResponse<CheckDetailGoodsVo> selectDetailGoods(CheckDetailRequestDto checkDetailRequestDto) {
        Page<CheckDetailRequestDto> page = new Page<>(checkDetailRequestDto.getCurrentPage(), checkDetailRequestDto.getPageSize());
        Page<CheckDetailGoodsVo> checkDetailGoodsVoPage = checkFacadeMapper.selectDetailGoods(page,checkDetailRequestDto.getEntryId());
        return PageResponse.of(
                checkDetailGoodsVoPage.getRecords(),
                (int) checkDetailGoodsVoPage.getTotal(),
                checkDetailRequestDto.getPageSize(),
                checkDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<CheckDetailLabVo> selectDetailLab( CheckDetailRequestDto checkDetailRequestDto) {
        Page<CheckDetailRequestDto> page = new Page<>(checkDetailRequestDto.getCurrentPage(), checkDetailRequestDto.getPageSize());
        Page<CheckDetailLab> checkDetailLabVoPage = checkFacadeMapper.selectDetailLab(page,checkDetailRequestDto.getEntryId());
        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckDetailLabToVo(checkDetailLabVoPage.getRecords()),
                (int) checkDetailLabVoPage.getTotal(),
                checkDetailRequestDto.getPageSize(),
                checkDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public List<LicenceSupervisionDataVo> selectLicenceSupervisionData(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectLicenceSupervisionData(checkDetailRequestDto.getLicenseNoClean());
    }

    @Override
    public List<CheckDetailResponseVo> selectTerritorialTimeDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectTerritorialTimeDetail(checkDetailRequestDto.getRecordNo(),checkDetailRequestDto.getEntryId());
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHead(CheckSplashedRequestDto checkRequestDto) {
        return checkFacadeMapper.selectDeclarationHead(checkRequestDto);
    }

    @Override
    public PageResponse<CheckDetailResponseVo> selectDeclarationBody(CheckSplashedRequestDto checkRequestDto) {
        Page<CheckSplashedRequestDto> page = new Page<>(checkRequestDto.getCurrentPage(), checkRequestDto.getPageSize());
        Page<HeadManifestExam> checkDetailResponseVoPage = checkFacadeMapper.selectDeclarationBody(page,checkRequestDto);
        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoPage.getRecords()),
                (int) checkDetailResponseVoPage.getTotal(),
                checkRequestDto.getPageSize(),
                checkRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<CheckDetailResponseVo> selectDeclarationInstr(CheckSplashedRequestDto checkRequestDto) {
        Page<CheckSplashedRequestDto> page = new Page<>(checkRequestDto.getCurrentPage(), checkRequestDto.getPageSize());
        Page<HeadManifestExam> checkDetailResponseVoPage = checkFacadeMapper.selectDeclarationInstr(page,checkRequestDto);
        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoPage.getRecords()),
                (int) checkDetailResponseVoPage.getTotal(),
                checkRequestDto.getPageSize(),
                checkRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<CheckDetailResponseVo> selectDeclarationExam(CheckSplashedRequestDto checkRequestDto) {
        Page<CheckSplashedRequestDto> page = new Page<>(checkRequestDto.getCurrentPage(), checkRequestDto.getPageSize());
        Page<HeadManifestExam> checkDetailResponseVoPage = checkFacadeMapper.selectDeclarationExam(page,checkRequestDto);
        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoPage.getRecords()),
                (int) checkDetailResponseVoPage.getTotal(),
                checkRequestDto.getPageSize(),
                checkRequestDto.getCurrentPage()
        );
    }

    @Override
    public List<CheckDetailResponseVo> selectChangPending(CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectChangPending(checkDetailRequestDto);
    }

    @Override
    public VirtualVo selectVirtualDate(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectVirtualDate(checkDetailRequestDto.getEntityName());
    }

    @Override
    public List<ReassignmentVo> selectReassignment(List<String> manifestIdList,List<String> entryIdList) {
        return checkFacadeMapper.selectReassignment(manifestIdList,entryIdList);
    }

    @Override
    public PageResponse<SearchManDetailVo> manCheckDataList(SearchManDetailRequestDto searchManDetailRequestDto) {
        Page<SearchManDetailRequestDto> page = new Page<>(searchManDetailRequestDto.getCurrentPage(), searchManDetailRequestDto.getPageSize());
        Page<HeadManifestExam> headManifestExam = checkFacadeMapper.manCheckDataList(page,searchManDetailRequestDto);
        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckSearchDetailToVo(headManifestExam.getRecords()),
                (int) headManifestExam.getTotal(),
                searchManDetailRequestDto.getPageSize(),
                searchManDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<SearchManDetailVo> manCheckData(SearchManDetailRequestDto searchManDetailRequestDto) {
        Page<SearchManDetailRequestDto> page = new Page<>(searchManDetailRequestDto.getCurrentPage(), searchManDetailRequestDto.getPageSize());
        Page<HeadManifestExam> headManifestExam = checkFacadeMapper.manCheckData(page,searchManDetailRequestDto);

        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckSearchDetailToVo(headManifestExam.getRecords()),
                (int) headManifestExam.getTotal(),
                searchManDetailRequestDto.getPageSize(),
                searchManDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<SearchMachineDetailVo> machineCode(SearchMachineDetailRequestDto searchManDetailRequestDto) {
        Page<SearchMachineDetailRequestDto> page = new Page<>(searchManDetailRequestDto.getCurrentPage(), searchManDetailRequestDto.getPageSize());
        Page<HeadManifestExam> headManifestExam = checkFacadeMapper.machineCode(page,searchManDetailRequestDto);

        return PageResponse.of(
                CheckDetailConvertor.INSTANCE.mapCheckSearchMachineDetailToVo(headManifestExam.getRecords()),
                (int) headManifestExam.getTotal(),
                searchManDetailRequestDto.getPageSize(),
                searchManDetailRequestDto.getCurrentPage()
        );
    }
}
