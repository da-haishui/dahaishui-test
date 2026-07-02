package edu.hut.zh;

import java.util.ArrayList;

public class GetClassDemo {
    public static void main(String[] args) throws ClassNotFoundException {
        // 方式1：通过类名.class（最安全，编译期检查）
//        获取的是className类型的变量
        System.out.println(ArrayList.class);
        Class<?> clazz1 = ArrayList.class;
//        System.out.println(clazz1);
        System.out.println("方式1:" + clazz1.getName());

        // 方式2：通过对象.getClass()（运行时获取）
        ArrayList<String> list = new ArrayList<>();
        Class<?> clazz2 = list.getClass();
        System.out.println("方式2:" + clazz2.getName());

        // 方式3：通过Class.forName()（最灵活，动态加载）
        Class<?> clazz3 = Class.forName("java.util.ArrayList");
        System.out.println("方式3:" + clazz3.getName());

        // 验证三个引用指向同一个Class对象
        System.out.println("是否同一个: " + (clazz1 == clazz2 && clazz2 == clazz3));
    }
}