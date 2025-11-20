package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 四种形态数据访问层
 *
 * @author jinwuang
 */
@Mapper
public interface FourFormMapper {

    /**
     * 政治生态画像-获取四种形态列表
     *
     * @param customCode 关区号
     * @param code 关号
     * @param status 状态
     *               
     * @return 某种形态信息列表
     */
    List<FourFormVO> getFourFormInfo(@Param("customCode") String customCode, @Param("code") String code, @Param("status") String status);
}
