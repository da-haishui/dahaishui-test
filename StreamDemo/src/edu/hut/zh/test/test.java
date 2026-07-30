package edu.hut.zh.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class test {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(1);

        list.add(2);
        list.add(3);
        list.add(4);
        Map<Integer, Integer> collect = list.stream().collect(Collectors.toMap(i -> i, i -> i * i));
        collect.forEach((k, v) -> System.out.println(k + ":" + v));
    }
}
