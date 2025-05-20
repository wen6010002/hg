package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckExceptionOperateMapper;
import cn.szhg.smartbrain.modeling.service.CheckExceptionOperateService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class CheckExceptionOperateServiceImpl implements CheckExceptionOperateService {

    @Autowired
    private CheckExceptionOperateMapper CheckExceptionOperateMapper;

    @Override
    public Page<CheckExceptionOperateVo> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, CheckExceptionOperateRequestDto CheckExceptionOperateRequestDto) {
        if (CheckExceptionOperateRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return CheckExceptionOperateMapper.queryCheckExceptionOperateOther(page,CheckExceptionOperateRequestDto,activeList);
        } else if (CheckExceptionOperateRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return CheckExceptionOperateMapper.queryCheckExceptionOperateOther(page,CheckExceptionOperateRequestDto,activeList);
        }else {
            return CheckExceptionOperateMapper.queryCheckExceptionOperate(page, CheckExceptionOperateRequestDto);
        }
    }

    @Override
    public DataTopVo getCheckExceptionOperateTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(CheckExceptionOperateMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(CheckExceptionOperateMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(CheckExceptionOperateMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
