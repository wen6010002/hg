package cn.szhg.profile.controller.personal;

import cn.szhg.profile.domain.service.personal.RelationService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数字画像-人物关系控制器
 * 提供关员人物关系图谱和关系统计的查询接口，包括同乡、同学、同事、亲属、
 * 同榜等多维度关系查询功能
 *
 * @author jinwuang
 */
@RestController
@RequestMapping("/personal/relation")
@RequiredArgsConstructor
public class RelationController {

    private final RelationService relationService;

    /**
     * 获取数字画像-人物关系数量统计
     * 查询关员与各类人物的关系数量统计信息
     *
     * @param code 关员编号/关号
     * @return 关系数量统计结果数据
     */
    @GetMapping("/getRelationNum")
    public Result<?> getRelationNum(String code) {
        return Result.success(relationService.getRelationNum(code));
    }

    /**
     * 获取数字画像-同乡关系图谱
     * 查询关员与同乡人士的关系网络图谱数据
     *
     * @param code 关员编号/关号
     * @return 同乡关系图谱数据结果
     */
    @GetMapping("/getTownsMenInfo")
    public Result<?> getTownsMenInfo(String code) {
        return Result.success(relationService.getTownsmenInfo(code));
    }

    /**
     * 获取数字画像-同学关系图谱
     * 查询关员与同学人士的关系网络图谱数据
     *
     * @param code 关员编号/关号
     * @return 同学关系图谱数据结果
     */
    @GetMapping("/getClassMateInfo")
    public Result<?> getClassMateInfo(String code) {
        return Result.success(relationService.getClassMateInfo(code));
    }

    /**
     * 获取数字画像-同事单位关系图谱
     * 查询关员在各单位的同事关系网络图谱数据
     *
     * @param code 关员编号/关号
     * @return 同事单位关系图谱数据结果
     */
    @GetMapping("/getColleagueUnit")
    public Result<?> getColleagueUnit(String code) {
        return Result.success(relationService.getColleagueUnit(code));
    }

    /**
     * 获取数字画像-亲属关系图谱
     * 查询关员的亲属关系网络图谱数据
     *
     * @param code 关员编号/关号
     * @return 亲属关系图谱数据结果
     */
    @GetMapping("/getRelativesInfo")
    public Result<?> getRelativesInfo(String code) {
        return Result.success(relationService.getRelativesInfo(code));
    }

    /**
     * 获取数字画像-同榜关系图谱
     * 查询关员与同年录取/入关人员的关系网络图谱数据
     *
     * @param code 关员编号/关号
     * @return 同榜关系图谱数据结果
     */
    @GetMapping("/getSameMannerInfo")
    public Result<?> getSameMannerInfo(String code) {
        return Result.success(relationService.getSameMannerInfo(code));
    }

    /**
     * 获取数字画像-指定单位同事关系图谱
     * 根据指定单位ID查询关员在该单位的同事关系网络图谱数据
     *
     * @param code   关员编号/关号
     * @param unitId 单位ID
     * @return 指定单位的同事关系图谱数据结果
     */
    @GetMapping("/getColleagueInfoByUnitId")
    public Result<?> getColleagueInfoByUnitId(String code, String unitId) {
        return Result.success(relationService.getColleagueInfoByUnitId(code, unitId));
    }

}
