package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.domain.entity.CompanyRel;
import cn.szhg.api.customsbusiness.dto.company.CompanyRequestDto;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CompanyFacadeMapper extends BaseMapper<CompanyRel> {
    Page<CompanyRel> getCompanyInfos(Page<CompanyRequestDto> PageResponse, @Param("dto") CompanyRequestDto companyRequestDto);
}
