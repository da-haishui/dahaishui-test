package edu.hut.zh;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
@Documented
public @interface MyAnnotation {
    String value() default "默认值";

    int priority() default 0;

    String[] tags() default {};
}
