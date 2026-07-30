package edu.hut.zh;

import edu.hut.zh.entity.Student;

import java.lang.reflect.Constructor;

public class Review2RefDemo {
    public static void main(String[] args) throws Exception {


        Class<?> clazz = Student.class;

        Constructor<?>[] constructors = clazz.getConstructors();
        for (Constructor<?> constructor : constructors) {
//            System.out.println(constructor);
            constructor.setAccessible(true);
            Class<?>[] parameters = constructor.getParameterTypes();

            Object[] obj = new Object[parameters.length];
            for (int i = 0; i < parameters.length; i++) {

//                System.out.println(parameters[i].getSimpleName());
                obj[i] = defaultField(parameters[i]);

            }
            Student stu0 = (Student) constructor.newInstance(obj);
            System.out.println(stu0);
        }
    }

    public static Object defaultField(Class<?> clazz) {
        if (clazz == String.class) {
            return "赵六";
        }
        if (clazz == int.class) {
            return 99;
        }
        return null;
    }
}
