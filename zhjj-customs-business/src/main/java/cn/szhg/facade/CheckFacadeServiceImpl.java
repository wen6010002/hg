package cn.szhg.facade;


import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.entity.CheckDetailGoodsVo;
import cn.szhg.api.entity.CheckDetailRequestDto;
import cn.szhg.infrastructure.clickhouse.mapper.CheckFacadeMapper;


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
    public List<CheckDetailGoodsVo> getDetail(CheckDetailRequestDto checkDetailRequestDto) {
        List<CheckDetailGoodsVo> checkDetailGoodsVo=checkFacadeMapper.selectGoodsFollowDetail(checkDetailRequestDto);
        if(checkDetailGoodsVo==null||checkDetailGoodsVo.size()==0){
            System.out.println("查询结果为空");
        }
        for(CheckDetailGoodsVo checkDetailGoodsVo1:checkDetailGoodsVo){
            System.out.println(checkDetailGoodsVo1);
        }
        return checkDetailGoodsVo;
    }

    @Override
    public void getCheckDetail() {

    }
}
