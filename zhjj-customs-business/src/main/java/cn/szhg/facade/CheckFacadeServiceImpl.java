package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;

import cn.szhg.api.customsbusiness.vo.check.*;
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
    public Page<CheckDetailWorkFlowVo> selectDetailWorkflow(Page<CheckDetailRequestDto> page,CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectDetailWorkflow(page,checkDetailRequestDto.getRecordNo());
    }

    @Override
    public Page<CheckDetailEntryWorkFlowVo> selectDetailEntryWorkflow(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectDetailEntryWorkflow(page,checkDetailRequestDto.getEntryId());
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
    public Page<CheckDetailGoodsVo> selectDetailGoods(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectDetailGoods(page,checkDetailRequestDto.getEntryId());
    }

    @Override
    public Page<CheckDetailLabVo> selectDetailLab(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectDetailLab(page,checkDetailRequestDto.getEntryId());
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
    public Page<CheckDetailResponseVo> selectDeclarationBody(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkRequestDto) {
        return checkFacadeMapper.selectDeclarationBody(page,checkRequestDto);
    }

    @Override
    public Page<CheckSplashedFlowVo> selectWorkFlow(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkRequestDto ) {
        return checkFacadeMapper.selectWorkFlow(page,checkRequestDto);
    }

    @Override
    public Page<CheckDetailResponseVo> selectDeclarationInstr(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectDeclarationInstr(page,checkDetailRequestDto);
    }

    @Override
    public Page<CheckDetailResponseVo> selectDeclarationExam(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectDeclarationExam(page,checkDetailRequestDto);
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
    public Page<HeadManifestExam> manCheckDataList(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto) {
        return checkFacadeMapper.manCheckDataList(page,searchManDetailRequestDto);
    }

    @Override
    public Page<HeadManifestExam> manCheckData(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto) {
        return checkFacadeMapper.manCheckData(page,searchManDetailRequestDto);
    }

    @Override
    public Page<HeadManifestExam> machineCode(Page<SearchMachineDetailRequestDto> page, SearchMachineDetailRequestDto searchManDetailRequestDto) {
        return checkFacadeMapper.machineCode(page,searchManDetailRequestDto);
    }
}
