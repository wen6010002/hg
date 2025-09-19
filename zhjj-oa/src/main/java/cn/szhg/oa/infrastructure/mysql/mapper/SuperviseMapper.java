package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 政治生态画像-监督相关
 * 数据访问层
 *
 * @author jinwuang
 */
@Mapper
public interface SuperviseMapper {

    /**
     * 获取政治监督（落实重大决策部署监督）-项目立项的数量
     *
     * @param unitName      单位名称
     * @param groupName     集团名称
     * @param timeCondition 时间条件
     * @return 项目立项数量
     */
    Integer getGreatDecisionNum(@Param("unitName") String unitName,
                                @Param("groupName") String groupName,
                                @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-监督报告的数量
     *
     * @param unitName      单位名称
     * @param groupName     集团名称
     * @param timeCondition 时间条件
     * @return 监督报告数量
     */
    Integer getGreatDecisionReportNum(@Param("unitName") String unitName,
                                      @Param("groupName") String groupName,
                                      @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取政治监督（落实重大决策部署监督）-发现问题的数量
     *
     * @param unitName      单位名称
     * @param groupName     集团名称
     * @param timeCondition 时间条件
     * @return 发现问题数量
     */
    Integer getGreatDecisionIssueNum(@Param("unitName") String unitName,
                                     @Param("groupName") String groupName,
                                     @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取专项监督立项-项目立项的数量
     *
     * @param unitName      单位名称
     * @param groupName     集团名称
     * @param timeCondition 时间条件
     * @return 项目立项数量
     */
    Integer getPatrolNum(@Param("unitName") String unitName,
                         @Param("groupName") String groupName,
                         @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取专项监督立项-监督报告的数量
     *
     * @param unitName      单位名称
     * @param groupName     集团名称
     * @param timeCondition 时间条件
     * @return 监督报告数量
     */
    Integer getPatrolReportNum(@Param("unitName") String unitName,
                               @Param("groupName") String groupName,
                               @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取专项监督立项-发现问题的数量
     *
     * @param unitName      单位名称
     * @param groupName     集团名称
     * @param timeCondition 时间条件
     * @return 发现问题数量
     */
    Integer getPatrolReportIssueNum(@Param("unitName") String unitName,
                                    @Param("groupName") String groupName,
                                    @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取整改任务落实的数量
     *
     * @return 整改任务落实数量
     */
    Integer getRectificationCount();

    /**
     * 获取监督工作日志的数量
     *
     * @return 监督工作日志数量
     */
    Integer getSuperviseLogCount();

    /**
     * 获取量化评估打分的数量
     *
     * @return 量化评估打分数量
     */
    Integer getExamineCount();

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