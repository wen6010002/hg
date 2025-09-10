package cn.szhg.smartbrain.largeScreen.service.impl;

import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.smartbrain.largeScreen.infrastructure.mysql.ScreenCluesMapper;
import cn.szhg.smartbrain.largeScreen.service.ScreenCluesService;
import cn.szhg.smartbrain.largeScreen.vo.ClearCustomsDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CluesDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CustomsCluesVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScreenCluesServiceImpl implements ScreenCluesService {

    private final ScreenCluesMapper screenCluesMapper;
    private final CheckFacadeService checkFacadeService;
    private final TravelFacadeService travelFacadeService;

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
}
