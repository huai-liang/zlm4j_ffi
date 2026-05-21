package com.sky.zlm4j.callback;

import java.lang.annotation.*;

/**
 * 回调函数元数据注解
 * 用于替代庞大的 CallbackType 枚举，实现注解驱动的动态映射
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface CallbackMeta {
    /**
     * 回调类型的唯一标识符（对应原枚举值）
     */
    String value();

    /**
     * 返回值类型，默认为 void
     */
    Class<?> returnType() default void.class;
}
