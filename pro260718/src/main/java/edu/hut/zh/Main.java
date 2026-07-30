package edu.hut.zh;

import edu.hut.zh.entity.User;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws Exception {
        Class clazz = User.class;
        //1.打印所有构造方法 输出包名，类名
        Constructor[] constructors = clazz.getDeclaredConstructors();
        System.out.println(constructors.length);
        System.out.println("构造方法: ");
        for (Constructor constructor : constructors) {
            System.out.println(constructor);
        }
        System.out.println("包名: " + clazz.getPackageName());
        System.out.println("类名: " + clazz.getSimpleName());
        //2.打印所有属性包括private
        Field[] declaredFields = clazz.getDeclaredFields();
        System.out.println("所有属性: ");
        for (Field field : declaredFields) {
            System.out.println(field.getType() + " " + field.getName());
        }
        //3.打印所有方法
        System.out.println("所以方法: ");
        Method[] declaredMethods = clazz.getDeclaredMethods();
        for (Method method : declaredMethods) {
            System.out.println("返回值: " + method.getReturnType() + " 方法名: " + method.getName());
        }
        //4.赋值name属性,并打印name
//        获取空参构造
        Constructor constructor = clazz.getDeclaredConstructor();
//        为private,得setAccessible
        constructor.setAccessible(true);
        User user = (User) constructor.newInstance();


//        获取属性,通过属性名
        Field nameField = clazz.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(user, "张三");
        user.getName();


        //4.调用print方法
        Method print = clazz.getDeclaredMethod("print");
        print.setAccessible(true);
        print.invoke(user);

        //5.调用run方法
        Method run = clazz.getDeclaredMethod("run");
        run.setAccessible(true);
        run.invoke(user);

    }
}