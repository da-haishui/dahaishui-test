package edu.hut.zh;

import java.lang.reflect.Field;

public class FieldModifyDemo {
    public static void main(String[] args) throws Exception {

        Student student = new Student();
        student.setAge(11);
        ;
        student.setName("张三");
        Student student2 = new Student("赵六", 33);

        Class<?> clazz = student.getClass();
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            System.out.println("变量:" + field.getName() + "类型:" + field.getType().getSimpleName());

            Object currentValue = field.get(student);
            if (currentValue != null) {
//                if (currentValue instanceof String) {
//                    System.out.println("当前名字为:" + currentValue);
//                    field.set(student, "李四");
//                } else if (currentValue instanceof Integer) {
//                    System.out.println("当前年龄为:" + currentValue);
//                    field.set(student, 20);
//                }
                if (field.getType().equals(int.class)) {
                    System.out.println("当前年龄为:" + currentValue);
                    field.set(student2, 50);
                }
                if (field.getType().equals(String.class)) {
                    field.set(student2, "王五");
                    System.out.println("当前名字为:" + currentValue);
                }
            }

        }
        System.out.println(student);

    }
}
