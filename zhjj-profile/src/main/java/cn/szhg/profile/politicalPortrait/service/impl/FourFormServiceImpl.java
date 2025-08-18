package cn.szhg.profile.politicalPortrait.service.impl;

import cn.szhg.profile.politicalPortrait.domain.constant.politicalportrait.PoliticalPortraitConstant;
import cn.szhg.profile.politicalPortrait.vo.fourform.FourFormCountVO;
import cn.szhg.profile.politicalPortrait.vo.fourform.FourFormVO;
import cn.szhg.profile.politicalPortrait.infrastructure.mysql.mapper.FourFormMapper;
import cn.szhg.profile.politicalPortrait.service.FourFormService;
import cn.szhg.profile.politicalPortrait.service.PoliticalPortraitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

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
        Future<Integer> first = executorService.submit(() -> fourFormMapper.firstFormInfo(finalUnitName).size());
        Future<Integer> second = executorService.submit(() -> fourFormMapper.secondFormInfo(finalUnitName).size());
        Future<Integer> third = executorService.submit(() -> fourFormMapper.thirdFormInfo(finalUnitName).size());
        Future<Integer> fourth = executorService.submit(() -> fourFormMapper.fourthFormInfo(finalUnitName).size());

        FourFormCountVO result = new FourFormCountVO();

        try {
            result.setFirst(first.get());
            result.setSecond(second.get());
            result.setThird(third.get());
            result.setFourth(fourth.get());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    @Override
    public List<FourFormVO> firstFormInfo(String unitName) {
        return fourFormMapper.firstFormInfo(unitName);
    }

    @Override
    public List<FourFormVO> secondFormInfo(String unitName) {
        return fourFormMapper.secondFormInfo(unitName);
    }

    @Override
    public List<FourFormVO> thirdFormInfo(String unitName) {
        return fourFormMapper.thirdFormInfo(unitName);
    }

    @Override
    public List<FourFormVO> fourthFormInfo(String unitName) {
        return fourFormMapper.fourthFormInfo(unitName);
    }

}
