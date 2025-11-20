package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.CrossFocusDetail;
import cn.szhg.api.customsbusiness.domain.entity.CrossPrescriptionDetail;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CrossDetailConvertor;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CrossFacadeService;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.infrastructure.clickhouse.mapper.CrossFacadeMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
    public MultiResponse<CrossFocusDetail> selectCrossFocusDetail(CrossDetailRequestDto crossDetailRequestDto) {
        return MultiResponse.of(crossFacadeMapper.selectCrossFocusDetail(crossDetailRequestDto));
    }

    @Override
    public SingleResponse<CrossPrescriptionDetailResponse> selectCrossPrescriptionDetail(CrossDetailRequestDto crossDetailRequestDto) {
        List<CrossPrescriptionDetail> details = crossFacadeMapper.selectCrossPrescriptionDetail(crossDetailRequestDto);
        List<CrossPrescriptionDetailResponseVo> checkDetailResponseVoList = CrossDetailConvertor.INSTANCE.mapCheckDetailToVo(details);
        Integer total = details.size();
        return SingleResponse.of(new CrossPrescriptionDetailResponse(checkDetailResponseVoList, total));
    }

    @Override
    public PageResponse<CrossPrescriptionDetailResponseVo> selectCrossPrescriptionDetailPage(CrossDetailRequestDto crossDetailRequestDto) {
        Page<CrossDetailRequestDto> page = new Page<>(crossDetailRequestDto.getCurrentPage(), crossDetailRequestDto.getPageSize());
        Page<CrossPrescriptionDetail> details = crossFacadeMapper.selectCrossPrescriptionDetailPage(page,crossDetailRequestDto);
        return PageResponse.of(
                CrossDetailConvertor.INSTANCE.mapCheckDetailToVo(details.getRecords()),
                (int) details.getTotal(),
                crossDetailRequestDto.getPageSize(),
                crossDetailRequestDto.getCurrentPage()
        );
    }

    @Override
    public PageResponse<CrossGoodsDetailResponseVo> selectCrossGoodsDetail(CrossDetailRequestDto crossDetailRequestDto) {
        Page<CrossDetailRequestDto> page = new Page<>(crossDetailRequestDto.getCurrentPage(), crossDetailRequestDto.getPageSize());
        Page<CrossGoodsDetailResponseVo> details = crossFacadeMapper.selectCrossGoodsDetail(page,crossDetailRequestDto.getInvtNO());

        return PageResponse.of(
                details.getRecords(),
                (int) details.getTotal(),
                crossDetailRequestDto.getPageSize(),
                crossDetailRequestDto.getCurrentPage()
        );
    }
}
