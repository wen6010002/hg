package cn.szhg.facade;


import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.GoodsCategoryVo;
import cn.szhg.infrastructure.clickhouse.mapper.TravelFacadeMapper;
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
public class TravelFacadeServiceImpl implements TravelFacadeService {

    @Autowired
    private TravelFacadeMapper travelFacadeMapper;

    @Override
    public String selectLicense(String license) {
        return travelFacadeMapper.selectLicense(license);
    }

    @Override
    public List<GoodsCategoryVo> selectGoodsCategory() {
        return travelFacadeMapper.selectGoodsCategory();
    }
}
