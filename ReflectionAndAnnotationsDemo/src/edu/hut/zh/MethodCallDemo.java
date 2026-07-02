package edu.hut.zh;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

public class MethodCallDemo {
    public static void main(String[] args) {
        Student student = new Student("张三", 99);

        Class<?> clazz = student.getClass();

        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            // 跳过静态方法、合成方法、桥梁方法
//
            if (Modifier.isStatic(method.getModifiers()) ||
                    method.isSynthetic() || method.isBridge()) {
                continue;
            }
            method.setAccessible(true);
            Class<?>[] parameterTypes = method.getParameterTypes();
            Object[] parameters = new Object[parameterTypes.length];
            for (int i = 0; i < parameterTypes.length; i++) {
                parameters[i] = generateParamValue(parameterTypes[i]);
            }

            try {
                Object returnValue = method.invoke(student, parameters);
                if (method.getReturnType() != void.class) {
                    System.out.println("方法" + method.getName() + "调用完成,返回值为:" + returnValue);
                } else {
                    System.out.println("方法" + method.getName() + "调用完成,无返回值");
                }
            } catch (Exception e) {
                System.out.println("方法" + method.getName() + "调用失败");
            }
        }
    }

    private static Object generateParamValue(Class<?> type) {
        if (type == String.class) return "测试参数";
        if (type == int.class || type == Integer.class) return 123;
        if (type == boolean.class || type == Boolean.class) return true;
        if (type == List.class) return Arrays.asList("a", "b", "c");
        if (type.isArray()) {
            return Array.newInstance(type.getComponentType(), 1);
        }
        return null;
    }
}
