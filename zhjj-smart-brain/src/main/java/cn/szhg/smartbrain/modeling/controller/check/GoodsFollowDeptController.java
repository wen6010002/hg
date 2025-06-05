package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.service.GoodsFollowDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class GoodsFollowDeptController {

    @Autowired
    private GoodsFollowDeptService goodsFollowDeptService;


    /**
     * 连续跟科列表页
     * @return
     */
    @PostMapping ("/queryGoodsFollowDept")
    public ResponseEntity<Page<GoodsFollowDeptVo>> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, @Validated @RequestBody GoodsFollowDeptRequestDto goodsFollowDeptRequestDto) {
        return ResponseEntity.ok(goodsFollowDeptService.queryGoodsFollowDept(page,goodsFollowDeptRequestDto));
    }


    /**
     * 连续跟科顶部数量统计
     * @return
     */
    @GetMapping ("/getGoodsFollowDeptTop")
    public ResponseEntity<DataTopVo> getGoodsFollowDeptTop() {
        return ResponseEntity.ok(goodsFollowDeptService.getGoodsFollowDeptTop());
    }

    /**
     * 连续跟科详情页
     * @return
     */
    @PostMapping ("/queryGoodsFollowDeptDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryGoodsFollowDeptDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(goodsFollowDeptService.queryGoodsFollowDeptDetail(checkDetailRequestDto));
    }
}
