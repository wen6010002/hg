package cn.szhg.profile.domain.service.politicalPortrait.impl;

import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.domain.service.politicalPortrait.FourFormService;
import cn.szhg.profile.infrastructure.async.AsyncTemplate;
import cn.szhg.profile.infrastructure.mysql.mapper.FourFormMapper;
import cn.szhg.profile.vo.politicalPortrait.fourform.FourFormCountVO;
import cn.szhg.profile.vo.politicalPortrait.fourform.FourFormVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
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

    private final AsyncTemplate asyncTemplate;

    @Override
    public FourFormCountVO getCount(String customCode) {
        String unitName = CustomsEnum.getCustomNameByCode(customCode);

        // 定义异步任务列表
        List<AsyncTemplate.AsyncTask<Object>> tasks = List.of(
                AsyncTemplate.AsyncTaskBuilder.task(() -> fourFormMapper.firstFormInfo(unitName).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> fourFormMapper.secondFormInfo(unitName).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> fourFormMapper.thirdFormInfo(unitName).size(), 0),
                AsyncTemplate.AsyncTaskBuilder.task(() -> fourFormMapper.fourthFormInfo(unitName).size(), 0)
        );

        // 执行所有异步任务
        List<Object> results = asyncTemplate.executeAllAsync(tasks, executorService);

        // 提取结果
        return new FourFormCountVO((Integer) results.get(0), (Integer) results.get(1), (Integer) results.get(2), (Integer) results.get(3));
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
