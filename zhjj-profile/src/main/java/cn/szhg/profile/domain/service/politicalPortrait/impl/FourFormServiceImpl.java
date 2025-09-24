package cn.szhg.profile.domain.service.politicalPortrait.impl;

import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.infrastructure.mysql.mapper.FourFormMapper;
import cn.szhg.profile.domain.service.politicalPortrait.FourFormService;
import cn.szhg.profile.vo.politicalPortrait.fourform.FourFormCountVO;
import cn.szhg.profile.vo.politicalPortrait.fourform.FourFormVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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

    @Override
    public FourFormCountVO getCount(String customCode) {

        String unitName = CustomsEnum.getCustomNameByCode(customCode);

        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.firstFormInfo(unitName).size(), executorService
        );
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.secondFormInfo(unitName).size(), executorService
        );
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.thirdFormInfo(unitName).size(), executorService
        );
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(
                () -> fourFormMapper.fourthFormInfo(unitName).size(), executorService
        );

        // 合并结果
        CompletableFuture.allOf(f1, f2, f3, f4).join();

        return new FourFormCountVO(f1.getNow(0),f2.getNow(0),
                f3.getNow(0),f4.getNow(0));
    }

    @Override
    public List<FourFormVO> firstFormInfo(String customCode) {
        String unitName = CustomsEnum.getCustomNameByCode(customCode);
        return fourFormMapper.firstFormInfo(unitName);
    }
    @Override
    public List<FourFormVO> secondFormInfo(String customCode) {
        String unitName = CustomsEnum.getCustomNameByCode(customCode);
        return fourFormMapper.secondFormInfo(unitName);
    }

    @Override
    public List<FourFormVO> thirdFormInfo(String customCode) {
        String unitName = CustomsEnum.getCustomNameByCode(customCode);
        return fourFormMapper.thirdFormInfo(unitName);
    }

    @Override
    public List<FourFormVO> fourthFormInfo(String customCode) {
        String unitName = CustomsEnum.getCustomNameByCode(customCode);
        return fourFormMapper.fourthFormInfo(unitName);
    }
}
