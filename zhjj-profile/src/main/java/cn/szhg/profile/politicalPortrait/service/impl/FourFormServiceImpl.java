package cn.szhg.profile.politicalPortrait.service.impl;

import cn.szhg.profile.politicalPortrait.domain.constant.politicalportrait.PoliticalPortraitConstant;
import cn.szhg.profile.politicalPortrait.infrastructure.mysql.mapper.FourFormMapper;
import cn.szhg.profile.politicalPortrait.service.FourFormService;
import cn.szhg.profile.politicalPortrait.service.PoliticalPortraitService;
import cn.szhg.profile.politicalPortrait.vo.fourform.FourFormCountVO;
import cn.szhg.profile.politicalPortrait.vo.fourform.FourFormVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.*;

/**
 * 政治生态画像-四种形态分析
 * 服务实现
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class FourFormServiceImpl implements FourFormService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final FourFormMapper fourFormMapper;

    private final PoliticalPortraitService politicalPortraitService;

    @Override
    public FourFormCountVO getCount(String unitName) {
        String finalUnitName = politicalPortraitService.filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.firstFormInfo(finalUnitName).size(), executorService
        );
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.secondFormInfo(finalUnitName).size(), executorService
        );
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.thirdFormInfo(finalUnitName).size(), executorService
        );
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.fourthFormInfo(finalUnitName).size(), executorService
        );

        // 合并结果
        CompletableFuture.allOf(f1, f2, f3, f4).join();

        return new FourFormCountVO(f1.getNow(0),f2.getNow(0),
                f3.getNow(0),f4.getNow(0));
    }

    @Override
    public List<FourFormVO> firstFormInfo(String unitName) {
        return fourFormMapper.firstFormInfo(unitName);
    }

    @Override
    public Integer firstFormCountByCode(String code) {
        return fourFormMapper.firstFormCountByCode(code);
    }

    @Override
    public List<FourFormVO> secondFormInfo(String unitName) {
        return fourFormMapper.secondFormInfo(unitName);
    }

    @Override
    public Integer secondFormCountByCode(String code) {
        return fourFormMapper.secondFormCountByCode(code);
    }

    @Override
    public List<FourFormVO> thirdFormInfo(String unitName) {
        return fourFormMapper.thirdFormInfo(unitName);
    }

    @Override
    public Integer thirdFormCountByCode(String code) {
        return fourFormMapper.thirdFormCountByCode(code);
    }

    @Override
    public List<FourFormVO> fourthFormInfo(String unitName) {
        return fourFormMapper.fourthFormInfo(unitName);
    }

    @Override
    public Integer fourthFormCountByCode(String code) {
        return fourFormMapper.fourthFormCountByCode(code);
    }

}
