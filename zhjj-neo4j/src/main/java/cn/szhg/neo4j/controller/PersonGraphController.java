package cn.szhg.neo4j.controller;

import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.neo4j.service.PersonGraphService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 人员关系图控制器
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/person")
public class PersonGraphController {

    private final PersonGraphService personGraphService;

    /**
     * 获取人员关系图关系数量
     *
     * @param code 关员编号
     * @return {@link RelationNum}
     */
    @GetMapping("/getRelationNum")
    public Result<?> getRelationNum(String code) {
        return Result.success(personGraphService.getRelationNum(code));
    }

    /**
     * 同学关系图谱
     *
     * @param code 关员编号
     */
    @GetMapping("/getClassMateInfo")
    public Result<?> getClassMateInfo(String code) {
        return Result.success(personGraphService.getClassMateInfo(code));
    }

    /**
     * 同乡关系图谱
     *
     * @param code 关员编号
     */
    @GetMapping("/getTownsmenInfo")
    public Result<?> getTownsmenInfo(String code) {
        return Result.success(personGraphService.getTownsmenInfo(code));
    }


    /**
     * 同榜关系图谱
     *
     * @param code 关员编号
     */
    @GetMapping("/getSameMannerInfo")
    public Result<?> getSameMannerInfo(String code) {
        return Result.success(personGraphService.getSameMannerInfo(code));
    }

    /**
     * 亲属关系图谱
     *
     * @param code 关员编号
     */
    @GetMapping("/getRelativesInfo")
    public Result<?> getRelativesInfo(String code) {
        return Result.success(personGraphService.getRelativesInfo(code));
    }

    /**
     * 同事单位关系图谱
     *
     * @param code 关员编号
     */
    @GetMapping("/getColleagueUnit")
    public Result<?> getColleagueUnit(String code) {
        return Result.success(personGraphService.getColleagueUnit(code));
    }

    /**
     * 根据单位获得同事关系图谱
     *
     * @param code   关员编号
     * @param unitId 单位编号
     */
    @GetMapping("/getColleagueInfoByUnitId")
    public Result<?> getColleagueInfoByUnitId(String code, String unitId) {
        return Result.success(personGraphService.getColleagueInfoByUnitId(code, unitId));
    }
}