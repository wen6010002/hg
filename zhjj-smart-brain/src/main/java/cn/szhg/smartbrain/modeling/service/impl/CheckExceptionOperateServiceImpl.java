package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.inspect.CheckExceptionOperateEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckExceptionOperateMapper;
import cn.szhg.smartbrain.modeling.service.CheckExceptionOperateService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class CheckExceptionOperateServiceImpl implements CheckExceptionOperateService {

    @Autowired
    private CheckExceptionOperateMapper checkExceptionOperateMapper;

    @Override
    public Page<CheckExceptionOperateVo> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, CheckExceptionOperateRequestDto CheckExceptionOperateRequestDto) {
        if (CheckExceptionOperateRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return checkExceptionOperateMapper.queryCheckExceptionOperateOther(page,CheckExceptionOperateRequestDto,activeList);
        } else if (CheckExceptionOperateRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return checkExceptionOperateMapper.queryCheckExceptionOperateOther(page,CheckExceptionOperateRequestDto,activeList);
        }else {
            return checkExceptionOperateMapper.queryCheckExceptionOperate(page, CheckExceptionOperateRequestDto);
        }
    }

    @Override
    public DataTopVo getCheckExceptionOperateTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(checkExceptionOperateMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(checkExceptionOperateMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(checkExceptionOperateMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createExceptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<CheckExceptionOperateEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        CheckExceptionOperateEntity checkExceptionOperateEntity = checkExceptionOperateMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(checkExceptionOperateEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(checkExceptionOperateEntity.getActive());
        allCluesEntityNew.setEntityName(checkExceptionOperateEntity.getEnterpriseName());
        allCluesEntityNew.setEntityType("稽查企业");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(checkExceptionOperateEntity.getCustomsCode());
        allCluesEntityNew.setAscription(checkExceptionOperateEntity.getHandlePersonNo()+ " "+ checkExceptionOperateEntity.getHandleName());
        allCluesEntityNew.setStartTime(checkExceptionOperateEntity.getBeginJobTime().toString());
        allCluesEntityNew.setEndTime(checkExceptionOperateEntity.getFinishJobTime().toString());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
