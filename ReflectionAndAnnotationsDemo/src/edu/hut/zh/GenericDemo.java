package edu.hut.zh;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GenericDemo {
    public static void main(String[] args) throws Exception {

//        泛型是编译时的语法糖，运行时会擦除，但反射提供了"时光倒流"的能力，让我们在运行时还能看到编译时的泛型信息。
//        泛型信息只保存在类定义、方法签名、字段声明中，不保存在方法体内。
        Method method = GenericDemo.class.getMethod("getNames");

        // 1. 获取泛型返回类型
        Type returnType = method.getGenericReturnType();
        System.out.println("原始返回类型: " + returnType);

        // 2. 获取实际泛型参数（只有ParameterizedType才有）
        if (returnType instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) returnType;
            Type[] actualArgs = pt.getActualTypeArguments();
            System.out.println("实际泛型参数: " + actualArgs[0]);
        }

        // 3. 演示类型擦除（运行时泛型信息已丢失）
        List<String> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        System.out.println("List<String> 和 List<Integer> 是否同一个Class: "
                + (list1.getClass() == list2.getClass())); // true！
    }

    // 定义一个带泛型的方法
    public List<String> getNames() {
        return new ArrayList<>();
    }
}