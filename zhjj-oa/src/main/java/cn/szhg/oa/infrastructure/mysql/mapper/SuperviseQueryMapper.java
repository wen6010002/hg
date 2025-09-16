package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 监督查询 Mapper 接口
 */
@Mapper
public interface SuperviseQueryMapper {

    /**
     * 获取整改任务落实的列表
     */
    List<XsxcVO> listRectification(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取监督工作日志的列表
     */
    List<XsxcVO> listSuperviseLog(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取量化评估打分列表
     */
    List<XsxcVO> listExamine(TimeCondition timeCondition, List<String> deptAndChildrenIds);

}