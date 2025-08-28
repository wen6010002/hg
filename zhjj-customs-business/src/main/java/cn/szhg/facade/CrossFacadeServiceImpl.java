package cn.szhg.facade;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.infrastructure.clickhouse.mapper.CrossFacadeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * clickhouse邮件查验通用查询
 */
@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class CrossFacadeServiceImpl implements CrossFacadeService {


    private final CrossFacadeMapper crossFacadeMapper;

    @Override
    public List<CrossFocusDetailResponseVo> selectCrossFocusDetail(CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeMapper.selectCrossFocusDetail(crossDetailRequestDto);
    }

    @Override
    public CrossPrescriptionDetailResponse selectCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto) {
        List<CrossPrescriptionDetailResponseVo> details = crossFacadeMapper.selectCrossPrescriptionDetail(crossDetailRequestDto);
        Integer total = details.size();
        // 封装返回结果
        CrossPrescriptionDetailResponse crossPrescriptionDetailResponse = new CrossPrescriptionDetailResponse(details, total);

        return crossPrescriptionDetailResponse;
    }

    @Override
    public PageResponse<CrossPrescriptionDetailResponseVo> selectCrossPrescriptionDetailPageResponse(PageResponse<CrossDetailRequestDto> PageResponse, CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeMapper.selectCrossPrescriptionDetailPage(PageResponse,crossDetailRequestDto);
    }

    @Override
    public PageResponse<CrossGoodsDetailResponseVo> selectCrossGoodsDetail(PageResponse<CrossDetailRequestDto> PageResponse, CrossDetailRequestDto crossDetailRequestDto) {
        return crossFacadeMapper.selectCrossGoodsDetail(PageResponse,crossDetailRequestDto.getInvtNO());
    }
}
