package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.CompanyRel;
import cn.szhg.api.customsbusiness.dto.company.CompanyRequestDto;
import cn.szhg.api.customsbusiness.service.CompanyFacadeService;
import cn.szhg.infrastructure.clickhouse.mapper.CompanyFacadeMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class CompanyFacadeServiceImpl implements CompanyFacadeService {

    @Autowired
    private CompanyFacadeMapper companyFacadeMapper;
    @Override
    public Page<CompanyRel> getCompanyInfos(Page<CompanyRequestDto> page, CompanyRequestDto companyRequestDto) {
        return companyFacadeMapper.getCompanyInfos(page,companyRequestDto);
    }
}
