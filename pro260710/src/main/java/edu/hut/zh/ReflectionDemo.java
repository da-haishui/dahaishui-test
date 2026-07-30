package edu.hut.zh;

import edu.hut.zh.entity.Student;

import java.lang.reflect.Field;

public class ReflectionDemo {
    public static void main(String[] args) {

        Student student = new Student(15, "张三");
        printField(student);

    }

    public static void printField(Object obj) {

        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();
        try {
            for (Field field : fields) {
                field.setAccessible(true);
                System.out.print(field.getName() + " : " + field.get(obj));
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
