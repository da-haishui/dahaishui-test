package edu.hut.zh.lambda;

import java.util.function.Function;

public class FunctionTest2 {
    public static void main(String[] args) {
        Function<Integer, Integer> function = (x) -> {
            return x * x;
        };
        System.out.println(function.apply(10));

    }
}
