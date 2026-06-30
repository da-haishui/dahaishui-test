package edu.hut.zh;

import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
//        Predicate是一个能传入参数的抽象方法,有一个boolean类型的返回值
//        Predicate的抽象方法是test(),需要传入参数;
        Predicate<String> predicate = String::isBlank;
        System.out.println(predicate.test(" 1"));
    }
}
