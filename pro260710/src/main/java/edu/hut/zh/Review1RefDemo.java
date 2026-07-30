package edu.hut.zh;

import edu.hut.zh.entity.Student;
import edu.hut.zh.entity.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Review1RefDemo {
    public static void main(String[] args) throws Exception {

//        获取类名的三种方式
//        第一种
//        Class<?> clazz = Class.forName("com.xxx.Student"); 必须写全限定类名
//        第二种
//        Student s1 = new Student();
//        Class<?> clazz3 = s1.getClass();
//        第三种
        Class<?> clazz = Student.class;
//        无参构造,获取构造不加s的话,是获取某个构造方法,如果不传参,获取的是无参构造,如果没有无参构造,会报错
        Student stu2 = (Student) clazz.getDeclaredConstructor().newInstance();
        stu2.setId(5);
        stu2.setName("张三");
        System.out.println(stu2);
//        获取构造方法,获取有参构造
        Constructor<?> constructor = clazz.getDeclaredConstructor(int.class, String.class);
        constructor.setAccessible(true);
        Student stu3 = (Student) constructor.newInstance(10, "李四");
        System.out.println(stu3);

        Field field = clazz.getDeclaredField("name");
        field.setAccessible(true);
        field.set(stu3, "王五");
        System.out.println(stu3);

        System.out.println(clazz.isAnnotationPresent(Test.class));
        Method method = clazz.getDeclaredMethod("printInfo");
        System.out.println(method.isAnnotationPresent(Test.class));
        Field field1 = clazz.getDeclaredField("age");

    }
}
