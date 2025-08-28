package cn.szhg.videoanalysisweb.domain.entity;

import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import cn.szhg.videoanalysisweb.jackson.DictEnumDeSerializer;


import java.io.Serializable;

/**
 * @author : wangqing
 * @description : 字典枚举基础接口
 * 继承该接口会在jackson默认增强显示字段
 * @create :  2021/12/21 10:19
 **/
@JsonDeserialize(using = DictEnumDeSerializer.class)
public interface IDictEnum<T extends Serializable> extends IEnum<T> {

    /**
     * 获取枚举实例
     *
     * @param clazz clazz
     * @param code  代码
     * @param <T>   T
     * @return 枚举实例
     */
    static <T extends IDictEnum> T getInstance(Class<T> clazz, String code) {
        T[] constants = clazz.getEnumConstants();

        for (T t : constants) {
            if (String.valueOf(t.getValue()).equals(code)) {
                return t;
            }
        }
        return null;
    }

    /**
     * 数据库中存储的值
     *
     * @return 数据库中存储的值
     */
    @JsonValue
    @Override
    T getValue();


    /**
     * 获取枚举描述
     *
     * @return 描述
     */
    String getDesc();


}
