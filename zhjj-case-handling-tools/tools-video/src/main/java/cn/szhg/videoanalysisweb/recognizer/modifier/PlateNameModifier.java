package cn.szhg.videoanalysisweb.recognizer.modifier;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;

import java.util.List;

/**
 * 车牌名称修改器
 */
public class PlateNameModifier implements ResultModifier {

    @Override
    public List<LegaVideoClipEntity> modify(List<LegaVideoClipEntity> clips) {
        for (int i = 0; i < clips.size(); i++) {
            LegaVideoClipEntity plate = clips.get(i);
            if (!plate.getPlate().startsWith("粤")) {
                plate.setPlateForeign(plate.getPlate());
                plate.setPlate("");
            }
        }
        return clips;
    }

    @Override
    public String getName() {
        return "车牌名称修改器";
    }
}
