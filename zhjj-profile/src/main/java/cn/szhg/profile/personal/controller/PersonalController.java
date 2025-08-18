package cn.szhg.profile.personal.controller;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.profile.personal.service.PersonalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数字画像
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/personal")
public class PersonalController {

    private final PersonalService personalService;

    /**
     * 数字画像
     * 行政画像 + 入关时间
     *
     * @param code 关号
     */
    @GetMapping("/getBasicInfo")
    public ResponseEntity<?> getBasicInfo(String code) {
        return ResponseEntity.ok(personalService.getBasicInfo(code));
    }

    /**
     * 数字画像-获取关系数量
     *
     * @param code 关号
     */
    @GetMapping("/getRelationNum")
    public ResponseEntity<?> getRelationNum(String code) {
        return ResponseEntity.ok(personalService.getRelationNum(code));
    }

    /**
     * 数字画像-职务变动
     *
     * @param code 关号
     */
    @GetMapping("/getWorkUpdateInfo")
    public ResponseEntity<?> getWorkUpdateInfo(String code) {
        return ResponseEntity.ok(personalService.getWorkUpdateInfo(code));
    }

    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     */
    @GetMapping("/getAssessment")
    public ResponseEntity<?> getAssessment(String code) {
        return ResponseEntity.ok(personalService.getAssessment(code));
    }

    /**
     * 数字画像-执纪监察情况
     *
     * @param code 关号
     */
    @GetMapping("/getIntegrity")
    public ResponseEntity<?> getIntegrity(String code) {
        return ResponseEntity.ok(personalService.getIntegrity(code));
    }

    /**
     * 数字画像-问题线索摘要
     *
     * @param code 关号
     */
    //todo 查询dflj_table表，位于zhjj_oa数据库, 返回问题线索摘要
    @GetMapping("/getProblemMainData")
    public ResponseEntity<?> getProblemMainData(String code) {
        //return ResponseEntity.ok(personalService.getProblemMainData(code));
        return null;
    }

    /**
     * 数字画像-党廉意见回复情况
     *
     * @param code 关号
     */
    //todo 跨库查询，查询xf_problem表，位于zhjj_oa数据库, 返回党廉意见回复情况
    @GetMapping("/getReply")
    public ResponseEntity<?> getReplyNew(String code) {
        //return ResponseEntity.ok(personalService.getReply(code));
        return null;
    }

    /**
     * 数字画像-诚信档案
     *
     * @param code 关号
     */
    @GetMapping("/getIntegrityInfo")
    public ResponseEntity<?> getIntegrityInfo(String code) {
        return ResponseEntity.ok(personalService.getIntegrityInfo(code));
    }

    /**
     * 数字画像-荣誉情况
     *
     * @param code 关号
     */
    @GetMapping("/getRewardInfo")
    public ResponseEntity<?> getRewardInfo(String code) {
        return ResponseEntity.ok(personalService.getRewardInfo(code));
    }
}
