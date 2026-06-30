package edu.hut.zh;

import java.util.function.Function;

public class TestMethodRef {
    public static void main(String[] args) {
        // Lambda 写法（参数显式）
        Function<Integer, String> func1 = (num) -> String.valueOf(num);

        // 方法引用写法（参数隐式）
        Function<Integer, String> func2 = String::valueOf;

        // 两种写法调用方式完全一样
        System.out.println(func1.apply(123));  // "123"
        System.out.println(func2.apply(456));  // "456"

        // 看到区别了吗？func2 写的时候没有参数，
        // 但调用 func2.apply(456) 时，456 会自动传给 String.valueOf！
    }
}