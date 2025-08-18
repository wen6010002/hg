package cn.szhg.profile.politicalPortrait.utils;

/**
 * 函数式编程
 * TraceCareerEntity方法引用
 *
 * @param <T>
 */
@FunctionalInterface
public interface FieldGetter<T> {
    String getFieldValue(T entity);
}
