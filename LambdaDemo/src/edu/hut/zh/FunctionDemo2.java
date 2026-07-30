package edu.hut.zh;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;

public class FunctionDemo2 {
    public static void main(String[] args) {

        String string = "112sasadf";


        Function<String, Integer> getLength = String::length;
        System.out.println(getLength.apply(string));
        Consumer<String> printString = System.out::println;
        printString.accept(string);

        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        list.forEach(System.out::println);


    }
}
