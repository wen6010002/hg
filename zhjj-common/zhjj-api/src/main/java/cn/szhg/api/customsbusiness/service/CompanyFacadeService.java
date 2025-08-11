package cn.szhg.api.customsbusiness.service;

import cn.szhg.api.customsbusiness.domain.entity.CompanyRel;
import cn.szhg.api.customsbusiness.dto.company.CompanyRequestDto;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface CompanyFacadeService {

    /**
     *企业信息
     * @param page 分页参数
     * @param companyRequestDto 企业信息入参
     * @return 企业信息出参
     */
    Page<CompanyRel> getCompanyInfos(Page<CompanyRequestDto> page, CompanyRequestDto companyRequestDto);
}
