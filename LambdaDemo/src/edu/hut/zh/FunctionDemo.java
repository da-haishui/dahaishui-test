package edu.hut.zh;

import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {

//        Function 是一个有参数有返回值的接口
//        Function用apply()传入参数
//        Function<String, Integer> fun = (str1) -> {
//            return str1.length();
//        };

//        这是引用方法形式
        Function<String, Integer> fun = String::length;

        System.out.println(fun.apply("def"));
    }
}
