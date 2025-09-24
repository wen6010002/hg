package cn.szhg.profile.domain.service.personal;

import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.profile.vo.personal.relation.PersonVO;

/**
 * 数字画像-人物关系-服务接口
 *
 * @author jinwuang
 */
public interface RelationService {

    /**
     * 数字画像-获取关系数量
     *
     * @param code 关号
     * @return 关系数量统计结果
     */
    RelationNum getRelationNum(String code);


    /**
     * 数字画像-同学关系图谱
     *
     * @param code 关号
     * @return 同学关系图谱数据结果
     */
    Atlas getClassMateInfo(String code);

    /**
     * 数字画像-同乡关系图谱
     *
     * @param code 关号
     * @return 同乡关系图谱数据结果
     */
    Atlas getTownsmenInfo(String code);

    /**
     * 数字画像-同榜关系图谱
     *
     * @param code 关号
     * @return 同榜关系图谱数据结果
     */
    Atlas getSameMannerInfo(String code);


    /**
     * 数字画像-同事单位关系图谱
     *
     * @param code 关号
     * @return 同事单位关系图谱数据结果
     */
    PersonVO getColleagueUnit(String code);

    /**
     * 数字画像-根据单位获得同事关系图谱
     *
     * @param code   关号
     * @param unitId 单位ID
     * @return 指定单位的同事关系图谱数据结果
     */
    Atlas getColleagueInfoByUnitId(String code, String unitId);

    /**
     * 数字画像-亲属关系图谱
     *
     * @param code 关员编号
     * @return 亲属关系图谱数据结果
     */
    Atlas getRelativesInfo(String code);
}
