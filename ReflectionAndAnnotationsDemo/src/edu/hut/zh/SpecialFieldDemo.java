package edu.hut.zh;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class SpecialFieldDemo {
    // 静态变量
    private static String STATIC_FIELD = "静态值";
    // final变量
    private final String FINAL_FIELD = "final值";

    public static void main(String[] args) throws Exception {
        SpecialFieldDemo instance = new SpecialFieldDemo();
        Class<?> clazz = SpecialFieldDemo.class;

        // 1. 操作静态变量
        Field staticField = clazz.getDeclaredField("STATIC_FIELD");
        staticField.setAccessible(true);

        // 静态变量传null即可，不需要对象实例
        String oldValue = (String) staticField.get(null);
        System.out.println("静态变量原值: " + oldValue);

        staticField.set(null, "新静态值");
        System.out.println("静态变量新值: " + staticField.get(null));

        // 2. 操作final变量（可以修改！但要特别处理）
        Field finalField = clazz.getDeclaredField("FINAL_FIELD");
        finalField.setAccessible(true);

        // 重要：必须清除final修饰符
        Field modifiersField = Field.class.getDeclaredField("modifiers");
        modifiersField.setAccessible(true);
        modifiersField.setInt(finalField, finalField.getModifiers() & ~Modifier.FINAL);

        finalField.set(instance, "新final值");
        System.out.println("final变量新值: " + finalField.get(instance));
    }
}