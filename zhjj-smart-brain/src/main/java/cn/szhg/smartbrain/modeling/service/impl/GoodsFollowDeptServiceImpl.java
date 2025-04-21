package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsFollowDeptMapper;
import cn.szhg.smartbrain.modeling.service.GoodsFollowDeptService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class GoodsFollowDeptServiceImpl implements GoodsFollowDeptService {

    @Autowired
    private GoodsFollowDeptMapper goodsFollowDeptMapper;
    @Override
    public Page<GoodsFollowDeptVo> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, GoodsFollowDeptRequestDto goodsFollowDeptRequestDto) {
        if (goodsFollowDeptRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return goodsFollowDeptMapper.queryGoodsFollowDeptOther(page,goodsFollowDeptRequestDto,activeList);
        } else if (goodsFollowDeptRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getUnActiveList();
            return goodsFollowDeptMapper.queryGoodsFollowDeptOther(page,goodsFollowDeptRequestDto,activeList);
        }else {
            // TODO: 2025/4/19  需要优化active是用数值还是字符
            HandelStatus status = HandelStatus.fromCode(goodsFollowDeptRequestDto.getActive());
            String activeString = status.getInfo();
            return goodsFollowDeptMapper.queryGoodsFollowDept(page, goodsFollowDeptRequestDto,activeString);
        }
    }

    @Override
    public DataTopVo getGoodsFollowDeptTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodsFollowDeptMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(goodsFollowDeptMapper.selectCustomsNum());
            dataTopVoNew.setDeptNum(goodsFollowDeptMapper.selectDeptNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
