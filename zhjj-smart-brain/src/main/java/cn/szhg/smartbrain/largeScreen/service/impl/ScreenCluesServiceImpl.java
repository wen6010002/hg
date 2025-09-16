package cn.szhg.smartbrain.largeScreen.service.impl;

import cn.szhg.smartbrain.largeScreen.infrastructure.mysql.mapper.ScreenCluesMapper;
import cn.szhg.smartbrain.largeScreen.service.ScreenCluesService;
import cn.szhg.smartbrain.largeScreen.vo.AddCluesDataVO;
import cn.szhg.smartbrain.largeScreen.vo.ClearCustomsDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CluesDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CustomsCluesVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScreenCluesServiceImpl implements ScreenCluesService {

    private final ScreenCluesMapper screenCluesMapper;

    @Override
    public CluesDataVO getCluesData() {


        CluesDataVO cluesDataVO = new CluesDataVO();

        List<String> tableNames = screenCluesMapper.getTableNames();

        Map<String, Integer> resultMap = new HashMap<>();

        for (String tableName : tableNames) {
            List<CustomsCluesVO> customsCluesVOS = screenCluesMapper.getCustomsClues(tableName);
            if (customsCluesVOS != null) {
                for (CustomsCluesVO vo : customsCluesVOS) {
                    if (vo != null && vo.getCustomsCode() != null) {
                        Integer number = vo.getCluesNumber() != null ? vo.getCluesNumber() : 0;
                        resultMap.merge(vo.getCustomsCode(), number, Integer::sum);
                    }
                }
            }
        }
        // 转换为 List<CustomsCluesVO>
        List<CustomsCluesVO> mergedList = resultMap.entrySet().stream()
                .map(entry -> {
                    CustomsCluesVO vo = new CustomsCluesVO();
                    vo.setCustomsCode(entry.getKey());
                    vo.setCluesNumber(entry.getValue());
                    return vo;
                })
                .collect(Collectors.toList());

        // 计算合并后的总线索数
        Integer totalClues = mergedList.stream()
                .mapToInt(CustomsCluesVO::getCluesNumber)
                .sum();

        // 设置到 VO
        cluesDataVO.setModelNumber(screenCluesMapper.getModelNumber());
        cluesDataVO.setAllCluesNumber(totalClues);
        cluesDataVO.setDetails(mergedList);

        return cluesDataVO;
    }

    @Override
    public ClearCustomsDataVO getClearData() {
        return screenCluesMapper.getClearData();
    }

    @Override
    public List<AddCluesDataVO> getAddCluesData() {
        List<String> tableNames = screenCluesMapper.getTableNames();
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = endTime.minusMonths(12);

        Map<String, AddCluesDataVO> resultMap = new HashMap<>();

        for (String tableName : tableNames) {
            List<AddCluesDataVO> customsCluesVOS = screenCluesMapper.getAddCustomsClues(tableName, startTime, endTime);
            if (customsCluesVOS != null) {
                for (AddCluesDataVO vo : customsCluesVOS) {
                    if (vo == null || vo.getMonths() == null) continue;

                    String month = vo.getMonths();
                    Integer total = vo.getCluesNumber() != null ? vo.getCluesNumber() : 0;
                    Integer unprocessed = vo.getUnprocessedNumber() != null ? vo.getUnprocessedNumber() : 0;

                    // 如果该月份已存在，累加；否则新建
                    resultMap.compute(month, (key, existingVo) -> {
                        if (existingVo == null) {
                            // 第一次出现该月份
                            AddCluesDataVO newVo = new AddCluesDataVO();
                            newVo.setMonths(month);
                            newVo.setCluesNumber(total);
                            newVo.setUnprocessedNumber(unprocessed);
                            return newVo;
                        } else {
                            // 累加已有值
                            existingVo.setCluesNumber(existingVo.getCluesNumber() + total);
                            existingVo.setUnprocessedNumber(existingVo.getUnprocessedNumber() + unprocessed);
                            return existingVo;
                        }
                    });
                }
            }
        }

        // 转换为列表并按月份排序
        return resultMap.values().stream()
                .sorted(Comparator.comparing(AddCluesDataVO::getMonths,
                        (m1, m2) -> {
                            try {
                                YearMonth ym1 = YearMonth.parse(m1);
                                YearMonth ym2 = YearMonth.parse(m2);
                                return ym1.compareTo(ym2);
                            } catch (Exception e) {
                                return m1.compareTo(m2);
                            }
                        }))
                .collect(Collectors.toList());
    }
}
