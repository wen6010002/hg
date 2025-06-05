package cn.szhg.facade;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;

import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.infrastructure.clickhouse.mapper.CheckFacadeMapper;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

/**
 * clickhouse查验通用查询
 */
@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class CheckFacadeServiceImpl implements CheckFacadeService {

    @Autowired
    private  CheckFacadeMapper checkFacadeMapper;
    @Override
    public Integer selectPersonName() {
        return checkFacadeMapper.selectPersonName();
    }

    @Override
    public List<CheckDetailResponseVo> selectGoodsFollowDetail(CheckDetailRequestDto checkDetailRequestDto) {
       return checkFacadeMapper.selectGoodsFollowDetail(checkDetailRequestDto);
    }


    @Override
    public IPage<CheckDetailResponseVo> selectHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto, int pageNum, int pageSize) {
        Page<CheckDetailResponseVo> res=new Page<>(pageNum,pageSize);
        List<CheckDetailResponseVo>list= checkFacadeMapper.selectHitNotCheckDetail(checkDetailRequestDto);
        res.setRecords(list);
        res.setSize(list.size());
        return res;
    }

    /*@Override
    public List<CheckDetailResponseVo> selectCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeMapper.selectCheckFocusDetail(checkDetailRequestDto);
    }*/
}
