package edu.hut.zh;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;

public class CreateObjectDemo {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Class.forName("edu.hut.zh.Student");
//        System.out.println(clazz.getName());
        Object student1 = clazz.getDeclaredConstructor().newInstance();
        System.out.println(student1);
        System.out.println(student1.getClass());
        System.out.println("==========================");


        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);
        constructor.setAccessible(true);
        System.out.println("构造器参数类型:" + Arrays.toString(constructor.getParameterTypes()));
        Object student2 = constructor.newInstance("张三", 1);
        System.out.println(student2);


        Method method = clazz.getDeclaredMethod("study", String.class);
        method.setAccessible(true);
        method.invoke(student2, "JAVA");


        System.out.println("==========================");
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        Class<?>[] paramTypes = constructors[0].getParameterTypes();
        for (int i = 0; i < paramTypes.length; i++) {
            System.out.println(paramTypes[i].getSimpleName());
        }


    }
}
