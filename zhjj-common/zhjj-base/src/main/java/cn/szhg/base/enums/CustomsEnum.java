package cn.szhg.base.enums;

import com.alibaba.fastjson2.annotation.JSONCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * customsEnum 关区枚举
 *
 * @author WuChaoRun
 * @createTime 2023/12/7 17:21:11
 */
@Getter
@AllArgsConstructor
public enum CustomsEnum {

    /**
     * 皇岗海关
     */
    皇岗海关("5301", "皇岗海关", "第一派"),
    /**
     * 罗湖海关
     */
    罗湖海关("5302", "罗湖海关", "第四派"),
    /**
     * 沙头角中英街
     */
    沙头角中英街("5303zyj", "沙头角中英街", "第六派"),
    /**
     * 沙头角海关
     */
    沙头角海关("5303", "沙头角海关", "第六派"),
    /**
     * 蛇口海关
     */
    蛇口海关("5304", "蛇口海关", "第七派"),
    /**
     * 福强海关
     */
    福强海关("5305", "福强海关", "第十五派"),
    /**
     * 笋岗海关
     */
    笋岗海关("5306", "笋岗海关", "第二十二派"),
    /**
     * 南头海关
     */
    南头海关("5307", "南头海关", "第十七派"),
    /**
     * 龙岗海关
     */
    龙岗海关("5308", "龙岗海关", "第二十七派"),
    /**
     * 布吉海关
     */
    布吉海关("5309", "布吉海关", "第二十一派"),
    /**
     * 淡水办
     */
    淡水办("5310", "淡水办", "无"),
    /**
     * 深关邮局
     */
    深关邮局("5314", "深关邮局", "第十三派"),
    /**
     * 深圳邮局海关
     */
    深圳邮局海关("5314", "深圳邮局海关", "第十三派"),
    /**
     * 惠东海关
     */
    惠东海关("5315", "惠东海关", "第三十一派"),
    /**
     * 大鹏海关
     */
    大鹏海关("5316", "大鹏海关", "第八派"),
    /**
     * 深机场关
     */
    机场海关("5317", "机场海关", "第二派"),
    /**
     * 梅林海关
     */
    梅林海关("5318", "梅林海关", "第十四派"),
    /**
     * 同乐海关
     */
    同乐海关("5319", "同乐海关", "第二十派"),
    /**
     * 文锦渡关
     */
    文锦渡关("5320", "文锦渡关", "第五派"),
    /**
     * 文锦渡海关
     */
    文锦渡海关("5320", "文锦渡海关", "第五派"),
    /**
     * 福田海关
     */
    福田海关("5321", "福田海关", "第二十三派"),
    /**
     * 深数统处
     */
    深数统处("5326", "深数统处", "无"),

    /**
     * 三门岛海关
     */
    三门岛海关("5332", "三门岛海关", "第十一派"),
    /**
     * 惠州海关
     */
    惠州海关("5206", "惠州海关", "第二十九派"),
    /**
     * 惠州港关
     */
    惠州港关("5338", "惠州港关", "第三十派"),
    /**
     * 惠州港海关
     */
    惠州港海关("5338", "惠州港海关", "第三十派"),
    /**
     * 坪山海关
     */
    坪山海关("5339", "坪山海关", "第二十八派"),
    /**
     * 沙湾海关
     */
    沙湾海关("5340", "沙湾海关", "第十六派"),
    /**
     * 深惠州关
     */
    深惠州关("5341", "深惠州关", "第二十九派"),
    /**
     * 深红海办
     */
    深红海办("5342", "深红海办", "无"),
    /**
     * 深盐物流
     */
    深盐物流("5343", "深盐物流", "无"),
    /**
     * 深圳湾关
     */
    深圳湾关("5345", "深圳湾关", "第三派"),
    /**
     * 深圳湾海关
     */
    深圳湾海关("5345", "深圳湾海关", "第三派"),
    /**
     * 深关大铲
     */
    深关大铲("5348", "深关大铲", "第十派"),
    /**
     * 大铲湾海关
     */
    大铲湾海关("5348", "大铲湾海关", "第十派"),
    /**
     * 前海港区
     */
    前海港区("5349", "前海港区", "无"),
    /**
     * 大运通关
     */
    大运通关("5350", "大运通关", "无"),
    /**
     * 前海保税
     */
    前海保税("5351", "前海保税", "无"),
    /**
     * 梅沙海关
     */
    梅沙海关("5352", "梅沙海关", "第二十四派"),
    /**
     * 西九龙关
     */
    西九龙关("5353", "西九龙关", "第十二派"),
    /**
     * 西九龙站海关
     */
    西九龙站海关("5353", "西九龙站海关", "第十二派"),
    /**
     * 莲塘海关
     */
    莲塘海关("5354", "莲塘海关", "第九派"),
    /**
     * 福中海关
     */
    福中海关("5355", "福中海关", "第十八派"),
    /**
     * 前海海关
     */
    前海海关("5356", "前海海关", "第十九派"),
    /**
     * 观澜海关
     */
    观澜海关("5357", "观澜海关", "第二十五派"),
    /**
     * 西沥海关
     */
    西沥海关("5358", "西沥海关", "第二十六派"),
    /**
     * 深圳海关风险防控分局
     */
    深圳海关风险防控分局("wu", "深圳海关风险防控分局", "第十八派"),
    /**
     * 风控分局
     */
    风控分局("wu", "风控分局", "第十八派"),
    /**
     * 监察室
     */
    监察室("wu1", "监察室", "监察室");


    /**
     * 关区代码
     */
    private final String code;
    /**
     * 关区名称*
     */
    private final String name;
    /**
     * 派驻组*
     */
    private final String group;

    /**
     * 根据关区代码获取关区*
     *
     * @param code 关区代码
     * @return 关区
     */
    @JSONCreator
    public static CustomsEnum getCustomByCode(String code) {
        for (CustomsEnum customs : CustomsEnum.values()) {
            if (customs.getCode().equals(code)) {
                return customs;
            }
        }
        return null;
    }

    /**
     * 根据关区名称获取关区*
     *
     * @param name 关区名称
     * @return 关区
     */
    @JSONCreator
    public static CustomsEnum getCustomByName(String name) {
        for (CustomsEnum customs : CustomsEnum.values()) {
            if (customs.getName().equals(name)) {
                return customs;
            }
        }
        return null;
    }

    /**
     * 根据关区代码获取关区名称
     *
     * @param code 关区代码
     * @return 关区名称
     */
    @JSONCreator
    public static String getCustomNameByCode(String code) {
        for (CustomsEnum customs : CustomsEnum.values()) {
            if (customs.getCode().equals(code)) {
                return customs.getName();
            }
        }
        return code;
    }

    /**
     * 根据关区名称获取关区代码*
     *
     * @param name 关区名称
     * @return 关区代码
     */
    @JSONCreator
    public static String getCustomCodeByName(String name) {
        for (CustomsEnum customs : CustomsEnum.values()) {
            if (customs.getName().equals(name)) {
                return customs.getCode();
            }
        }
        return name;
    }

    /**
     * 根据关区代码获取派驻组
     *
     * @param code 关区代码
     * @return 派驻组
     */
    @JSONCreator
    public static String getCustomGroupByCode(String code) {
        for (CustomsEnum customs : CustomsEnum.values()) {
            if (customs.getCode().equals(code)) {
                return customs.getGroup();
            }
        }
        return code;
    }

    /**
     * 根据关区名称获取派驻组
     *
     * @param name 关区名称
     * @return 派驻组
     */
    @JSONCreator
    public static String getCustomGroupByName(String name) {
        for (CustomsEnum customs : CustomsEnum.values()) {
            if (customs.getName().equals(name)) {
                return customs.getGroup();
            }
        }
        return name;
    }

}
