package edu.hut.zh;

import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;

public class ReviewConstructorCreate {
    public static void main(String[] args) {

        Class clazz = Student.class;
        Student student = null;
        Constructor[] constructors = clazz.getDeclaredConstructors();
        for (Constructor constructor : constructors) {

            constructor.setAccessible(true);
            Class[] parameters = constructor.getParameterTypes();
            Object[] temp = new Object[parameters.length];
            for (int i = 0; i < parameters.length; i++) {

                temp[i] = generaterPar(parameters[i]);
            }

            try {
                student = (Student) constructor.newInstance(temp);
                System.out.println("创建成功");
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        System.out.println(student);

    }

    public static Object generaterPar(Class parameter) {
//        if (parameter == String.class) {
//            return "测试用例";
//        } else if (parameter == int.class) {
//            return 1;
//        } else {
//            return null;
//        }

        if (parameter == String.class) {
            return "测试用例";
        }
        if (parameter == int.class) {
            return 1;
        }
        return null;


    }
}
