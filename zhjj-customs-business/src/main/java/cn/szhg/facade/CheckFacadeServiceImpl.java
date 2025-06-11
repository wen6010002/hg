package cn.szhg.facade;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;

import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.infrastructure.clickhouse.mapper.CheckFacadeMapper;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Autowired
    private  CheckFacadeMapper checkFacadeMapper;
    @Override
    public Integer selectPersonName() {
        return checkFacadeMapper.selectPersonName();
    }

    @Override
    public List<CheckDetailResponseVo> selectGoodsFollowDetail(CheckDetailRequestDto checkDetailRequestDto) {
       return checkFacadeMapper.selectGoodsFollowDetail(checkDetailRequestDto);
    }


    @Override
    public List<CheckDetailResponseVo> selectHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectHitNotCheckDetail(checkDetailRequestDto.getRecordNo());
    }

    @Override
    public List<CheckDetailResponseVo> selectCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        if(checkDetailRequestDto.getEntityName().equals("太一")|| checkDetailRequestDto.getEntityName().equals("孟德")|| checkDetailRequestDto.getEntityName().equals("才裕")){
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
    public List<CheckDetailResponseVo> selectTerritorialTimeDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectTerritorialTimeDetail(checkDetailRequestDto.getRecordNo(),checkDetailRequestDto.getEntryId());
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHeadForGoodsFollowDept(CheckRequestDto checkRequestDto) {
        return checkFacadeMapper.getDeclarationHeadForGoodsFollowDept(checkRequestDto);
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHead_sql_hnc(CheckRequestDto checkRequestDto) {
        String recordNo=checkRequestDto.getRecord_no();
        return checkFacadeMapper.selectDeclarationHead_sql_hnc(recordNo);
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHead_sql_ot(CheckRequestDto checkRequestDto) {
        String manfiestId=checkRequestDto.getManfiest_id();
        return checkFacadeMapper.selectDeclarationHead_sql_ot(manfiestId);
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHead_sql_mf(CheckRequestDto checkRequestDto) {
        String manifestId=checkRequestDto.getManfiest_id();
        String contaId=checkRequestDto.getConta_id();
        return checkFacadeMapper.selectDeclarationHead_sql_mf(manifestId,contaId);
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHead_sql_mdf(CheckRequestDto checkRequestDto) {
        String manifestId=checkRequestDto.getManfiest_id();
        String veLicense=checkRequestDto.getVe_license();
        return checkFacadeMapper.selectDeclarationHead_sql_mdf(manifestId,veLicense);
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHead_sql_md(CheckRequestDto checkRequestDto) {
        String manifestId=checkRequestDto.getManfiest_id();
        String contaId=checkRequestDto.getConta_id();
        return checkFacadeMapper.selectDeclarationHead_sql_md(manifestId,contaId);
    }

    @Override
    public List<CheckDetailResponseVo> selectDeclarationHead_sql_otm(CheckRequestDto checkRequestDto) {
        String manifestId=checkRequestDto.getManfiest_id();
        return checkFacadeMapper.selectDeclarationHead_sql_otm(manifestId);
    }
}
