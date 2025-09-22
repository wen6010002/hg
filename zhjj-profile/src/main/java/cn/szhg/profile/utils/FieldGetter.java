package cn.szhg.profile.utils;

/**
 * 函数式接口
 * 用于获取TraceCareerEntity对象中字段值的通用方法引用接口
 * 支持函数式编程，可以传递方法引用作为参数
 *
 * @author jinwuang
 * @param <T> 泛型参数，表示实体类类型
 */
@FunctionalInterface
public interface FieldGetter<T> {
    /**
     * 获取实体对象中指定字段的值
     * 通过方法引用的方式调用实体类的getter方法获取字段值
     *
     * @param entity 实体对象实例
     * @return 字段值字符串
     */
    String getFieldValue(T entity);
}
