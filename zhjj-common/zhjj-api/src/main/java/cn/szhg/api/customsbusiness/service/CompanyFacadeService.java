package cn.szhg.api.customsbusiness.service;

import cn.szhg.api.customsbusiness.domain.entity.CompanyRel;
import cn.szhg.api.customsbusiness.dto.company.CompanyRequestDto;
import cn.szhg.base.response.PageResponse;


public interface CompanyFacadeService {

    /**
     *企业信息
     * @param companyRequestDto 企业信息入参
     * @return 企业信息出参
     */
    PageResponse<CompanyRel> getCompanyInfos(CompanyRequestDto companyRequestDto);
}
