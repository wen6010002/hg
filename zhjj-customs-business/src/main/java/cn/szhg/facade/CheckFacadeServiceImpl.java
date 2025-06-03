package cn.szhg.facade;


import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.infrastructure.clickhouse.mapper.CheckFacadeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * clickhouse查验通用查询
 */
@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class CheckFacadeServiceImpl implements CheckFacadeService {

    @Autowired
    private CheckFacadeMapper checkFacadeMapper;
    @Override
    public Integer selectPersonName() {
        return checkFacadeMapper.selectPersonName();
    }
}
