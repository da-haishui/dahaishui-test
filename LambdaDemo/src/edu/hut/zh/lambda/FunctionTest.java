package edu.hut.zh.lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FunctionTest {
    public static void main(String[] args) {


        Function<String, Integer> functiontest = (s) -> {
            return s.length();
        };
        System.out.println(functiontest.apply("abc"));
    }
}
