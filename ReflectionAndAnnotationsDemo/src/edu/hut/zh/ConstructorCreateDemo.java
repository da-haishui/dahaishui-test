package edu.hut.zh;

import java.lang.reflect.Constructor;

public class ConstructorCreateDemo {
    public static void main(String[] args) {


        Student student = null;
        System.out.println(student);

        Class<?> clazz1 = Student.class;
        Constructor[] constructors = clazz1.getConstructors();
        for (Constructor c : constructors) {
            c.setAccessible(true);
            Class<?>[] parameterTypes = c.getParameterTypes();
            Object[] arg = new Object[parameterTypes.length];
            for (int i = 0; i < parameterTypes.length; i++) {
                arg[i] = generateDefaultValue(parameterTypes[i]);

            }

            try {
//                Object instance = c.newInstance(arg);
                student = (Student) c.newInstance(arg);
                System.out.println("创建成功");
                break;
            } catch (Exception e) {
                System.out.println("创建失败");
            }

        }

        System.out.println(student);
    }

    public static Object generateDefaultValue(Class<?> parameterTypes) {

        if (parameterTypes == String.class) return "default";
        if (parameterTypes == int.class || parameterTypes == Integer.class) return 10;
        if (parameterTypes == boolean.class || parameterTypes == Boolean.class) return false;
//        if (parameterTypes.isEnum()) return parameterTypes.getEnumConstants()[0];
        return null;
    }
}
