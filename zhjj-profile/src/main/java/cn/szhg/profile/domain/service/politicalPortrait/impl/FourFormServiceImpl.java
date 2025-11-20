package cn.szhg.profile.domain.service.politicalPortrait.impl;

import cn.szhg.profile.domain.enums.politicalPortrait.FourFormEnum;
import cn.szhg.profile.domain.service.politicalPortrait.FourFormService;
import cn.szhg.profile.infrastructure.mysql.mapper.FourFormMapper;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormCountVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormVO;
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
        // 异步获取四种形态数据
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> fourFormMapper.getFourFormInfo(customCode, null, FourFormEnum.FIRST.getCode()).size(), executorService);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> fourFormMapper.getFourFormInfo(customCode, null, FourFormEnum.SECOND.getCode()).size(), executorService);
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(() -> fourFormMapper.getFourFormInfo(customCode, null, FourFormEnum.THIRD.getCode()).size(), executorService);
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(() -> fourFormMapper.getFourFormInfo(customCode, null, FourFormEnum.FOURTH.getCode()).size(), executorService);
        // 合并所有异步任务结果
        CompletableFuture.allOf(f1, f2, f3, f4).join();
        // 提取结果
        return new FourFormCountVO(f1.getNow(0), f2.getNow(1), f3.getNow(2), f4.getNow(3));
    }

    @Override
    public List<FourFormVO> getFourFormInfo(String customCode, String status) {
        return fourFormMapper.getFourFormInfo(customCode, null, status);
    }
}
