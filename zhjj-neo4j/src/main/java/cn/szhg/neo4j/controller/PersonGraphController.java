package cn.szhg.neo4j.controller;

import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.neo4j.domain.dto.PersonDto;
import cn.szhg.neo4j.service.PersonGraphService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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
     * 创建人员节点
     */
    @PostMapping("/add")
    public Result<?> createPerson(@RequestBody PersonDto personDto) {
        return Result.success(personGraphService.createPerson(personDto));
    }

    /**
     * 更新人员信息
     */
    @PutMapping("/update")
    public Result<?> updatePerson(Long personId, @RequestBody PersonDto personDto) {
        return Result.success(personGraphService.updatePerson(personId, personDto));
    }

    /**
     * 删除人员节点
     */
    @DeleteMapping("delete/{personId}")
    public Result<?> deletePerson(@PathVariable Long personId) {
        return Result.success(personGraphService.deletePerson(personId));
    }

    /**
     * 根据姓名查找人员
     */
    @GetMapping("findPersonByName")
    public Result<?> findPersonByName(String name) {
        return Result.success(personGraphService.findPersonByName(name));
    }

    /**
     * 根据身份证查找人员
     */
    @GetMapping("/findPersonByIdCard")
    public Result<?> findPersonByIdCard(String idCard) {
        return Result.success(personGraphService.findPersonByIdCard(idCard));
    }

    /**
     * 查找人员关系网络
     */
    @GetMapping("/findPersonNetwork")
    public Result<?> findPersonNetwork(Long personId, @RequestParam(defaultValue = "2") Integer depth) {
        return Result.success(personGraphService.findPersonNetwork(personId, depth));
    }

    /**
     * 查找两个人之间的关系路径
     */
    @GetMapping("/findRelationshipPath")
    public Result<?> findRelationshipPath(Long person1Id, Long person2Id) {
        return Result.success(personGraphService.findRelationshipPath(person1Id, person2Id));
    }

    /**
     * 根据部门查找人员列表
     */
    @GetMapping("/findPersonsByDepartment")
    public Result<?> findPersonsByDepartment(String department) {
        return Result.success(personGraphService.findPersonsByDepartment(department));
    }

    /**
     * 创建人员之间的关系
     */
    @PostMapping("/relationship")
    public Result<?> createPersonRelationship(@RequestParam Long person1Id,
                                                @RequestParam Long person2Id, 
                                                @RequestParam String relationshipType) {
        return Result.success(personGraphService.createPersonRelationship(person1Id, person2Id, relationshipType));
    }

    /**
     * 分析人员影响力
     */
    @GetMapping("/influence")
    public Result<?> analyzePersonInfluence(@RequestParam(defaultValue = "10") Integer limit) {
        return Result.success(personGraphService.analyzePersonInfluence(limit));
    }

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
}