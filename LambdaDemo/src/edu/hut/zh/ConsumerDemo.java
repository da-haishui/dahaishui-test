package edu.hut.zh;

import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {

//      Consumer接口的抽象方法时accept(),用于接收一个变量
//        Consumer的特点是只进不出,有参数进去但没有返回值
//        String s = "abc";
//        s 是 Lambda 的形式参数，代表 accept 方法传入的实际值，执行时会被替换为 "abc"
        Consumer<String> consumer = s -> System.out.println(s);
        consumer.accept("abc");

//        当 Lambda 体只是简单地调用一个已有方法，且参数完全匹配时，可以缩写为方法引用
        Consumer<String> consumer1 = System.out::println;
        consumer1.accept("bcd");

    }
}
