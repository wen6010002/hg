package cn.szhg.smartbrain.modeling.entity.utils;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.travel.GoodsCategoryVo;
import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import cn.szhg.smartbrain.modeling.service.ModelInfoService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
* 物品处置模型的物品类别转换
* */
@Component
@RequiredArgsConstructor
public class GoodsCategoryMapperUtils {

    private final TravelFacadeService travelFacadeService;
    private final ModelInfoService modelInfoService;
    private static final Map<String, String> CATEGORY_MAPPING = new HashMap<>();

    @PostConstruct
    public void init() {
        List<GoodsCategoryVo> goodsCategoryVos = travelFacadeService.selectGoodsCategory().getDatas();
        for (GoodsCategoryVo goodsCategoryVo : goodsCategoryVos) {
            CATEGORY_MAPPING.put(goodsCategoryVo.getCategoryCode(), goodsCategoryVo.getCategoryName());
        }
    }

    /**
     * 根据输入的 code 获取对应的 name
     *
     * @param code 输入的 code
     * @return name，如果不存在则返回 null
     */
    public static String getMappingValue(String code) {
        return CATEGORY_MAPPING.get(code);
    }




    private static final Map<String, String> MODEL_NAME_MAPPING = new HashMap<>();

    @PostConstruct
    public void modelNAmeInit() {
        List<ModelInfo> modelInfo = modelInfoService.queryModelInfo();
        for (ModelInfo modelInfos : modelInfo) {
            MODEL_NAME_MAPPING.put(modelInfos.getModelCode(), modelInfos.getModelName());
        }
    }

    /**
     * 根据输入的 code 获取对应的 name
     *
     * @param code 输入的 code
     * @return name，如果不存在则返回 null
     */
    public static String getModelNameMappingValue(String code) {
        return MODEL_NAME_MAPPING.get(code);
    }
}
