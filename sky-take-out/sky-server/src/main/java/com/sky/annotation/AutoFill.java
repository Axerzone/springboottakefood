package com.sky.annotation;

import com.sky.enumeration.OperationType;

import java.lang.annotation.*;

/*
自定义注解,用于标记某些方法，以便用于aop操作
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface AutoFill {
    //mapper中方法操作的类型（Update/Insert）
    OperationType value();
}
