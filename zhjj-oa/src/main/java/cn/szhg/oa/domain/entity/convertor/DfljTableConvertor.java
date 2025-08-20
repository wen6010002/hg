package cn.szhg.oa.domain.entity.convertor;

import cn.szhg.api.oa.response.data.DfljTableInfo;
import cn.szhg.oa.domain.entity.DfljTable;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 档案流转表实体转换器
 * @author system
 * @since 2025-08-20
 */
@Mapper
public interface DfljTableConvertor {
    
    DfljTableConvertor INSTANCE = Mappers.getMapper(DfljTableConvertor.class);
    
    /**
     * 实体转换为响应对象
     *
     * @param dfljTable 档案流转表实体
     * @return 档案流转信息响应对象
     */
    DfljTableInfo mapToVo(DfljTable dfljTable);
}