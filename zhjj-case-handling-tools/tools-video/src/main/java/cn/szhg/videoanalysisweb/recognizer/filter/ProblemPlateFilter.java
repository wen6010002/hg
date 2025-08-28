package cn.szhg.videoanalysisweb.recognizer.filter;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * 问题车牌过滤器
 */
@Slf4j
public class ProblemPlateFilter implements ResultFilter {

    @Override
    public List<LegaVideoClipEntity> filter(List<LegaVideoClipEntity> clips) {
        List<LegaVideoClipEntity> result = new ArrayList<>();
        for (LegaVideoClipEntity plate : clips) {
            // 筛选 1.粤Z只能是黑色，不符合的去掉。2.中文开头的话只能是粤开头，中文结束的话只能是港或澳结尾。3.结尾是中文，开头只能是粤 4. 如果位置几乎相同 则取置信度最高的
            // 1.  videoClip的color属性是黑色 与 plate只能是"粤Z"开头 必须同时满足才能 save
            if (plate.getColor().equals("黑色") || plate.getPlate().startsWith("粤Z")) {
                if (!(plate.getColor().equals("黑色") && plate.getPlate().startsWith("粤Z") && plate.getPlate().length() == 7 && (plate.getPlate().endsWith("港") || plate.getPlate().endsWith("澳")))) {
                    log.info("问题数据筛选出");
                    log.info(plate.toString());
                    continue;
                }
            }
            result.add(plate);
        }
        return result;
    }

    @Override
    public String getName() {
        return "问题车牌过滤器";
    }
}
