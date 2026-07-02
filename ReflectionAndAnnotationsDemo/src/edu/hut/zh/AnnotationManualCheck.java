package edu.hut.zh;

import java.lang.annotation.Annotation;

public class AnnotationManualCheck {
    public static void main(String[] args) {
        // 先检查类上是否有注解（编译期就能看到）
        Class<AnnotationUsage> clazz = AnnotationUsage.class;

        // 判断是否被MyAnnotation修饰
        boolean hasAnnotation = clazz.isAnnotationPresent(MyAnnotation.class);
        System.out.println("类上是否有MyAnnotation: " + hasAnnotation);

        // 获取注解信息（这里只是读取，还没用反射动态处理）
        MyAnnotation annotation = clazz.getAnnotation(MyAnnotation.class);
        if (annotation != null) {
            System.out.println("注解值: " + annotation.value());
            System.out.println("优先级: " + annotation.priority());
        }
    }
}