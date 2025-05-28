package cn.szhg.machine.producer.infrastructure.clickhouse;

import cn.szhg.machine.producer.domain.entity.HeadManifestExam;
import cn.szhg.machine.producer.domain.entity.HeadManifestExamQuery;
import cn.szhg.machine.producer.domain.entity.TradeCreditWithAreaReal;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HeadManifestExamMapper extends BaseMapper<HeadManifestExam> {

    List<HeadManifestExam> selectListByIds(List<String> entryIds);

    Integer count(@Param("query")HeadManifestExamQuery query);

    /**
     * @param query
     * @return
     */
    Page<HeadManifestExam> selectList(Page<HeadManifestExam> page,@Param("query") HeadManifestExamQuery query);


    /**
     * 根据单号查询经营单位行用等级 和 卸货区域方位 sql语句
     * @param entryIds
     * @return
     * SELECT TRADE_NAME_CREDIT, AREA_REAL
     * FROM  head_manifest_exam  where INSPECTION_RECORD_NO = '530420250040790167'
     *
     */
    List<TradeCreditWithAreaReal> selectTradeCreditWithAreaReal(List<String> entryIds);

    Integer selectTradeNameCredit(String tradeName);


    /**
     * 根据报关单号查询单号齐不齐全 todo 暂时 没有实时数据 不做
     * @param query
     * @return
     */
}
