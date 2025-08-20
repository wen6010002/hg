package cn.szhg.oa.domain.entity.convertor;

import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.oa.domain.entity.XfProblem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 信访问题表实体转换器
 * @author system
 * @since 2025-08-20
 */
@Mapper
public interface XfProblemConvertor {
    
    XfProblemConvertor INSTANCE = Mappers.getMapper(XfProblemConvertor.class);
    
    /**
     * 实体转换为响应对象
     *
     * @param xfProblem 信访问题表实体
     * @return 信访问题信息响应对象
     */
    @Mapping(source = "attribute01", target = "personName")
    @Mapping(source = "attribute02", target = "customsCode")
    @Mapping(source = "attribute03", target = "disciplinaryViolation")
    @Mapping(source = "attribute04", target = "illegalBehavior")
    XfProblemInfo mapToVo(XfProblem xfProblem);
}