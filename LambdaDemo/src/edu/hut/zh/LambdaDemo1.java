package edu.hut.zh;

import java.util.function.IntBinaryOperator;

public class LambdaDemo1 {
    public static void main(String[] args) {

//        需要创建一个对象来接住lambda函数
        IntBinaryOperator intBinaryOperator = (int a, int b) -> {
            return (a + b);
        };
//        intBinaryOperator是一个对象,不能直接打印,需要调用其内部的方法
        System.out.println(intBinaryOperator.applyAsInt(3, 4));

    }
}
