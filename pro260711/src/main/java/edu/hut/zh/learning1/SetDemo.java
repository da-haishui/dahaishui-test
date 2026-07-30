package edu.hut.zh.learning1;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {

        Set set = new HashSet();
        set.add("a");
        set.add("b");
        set.add("c");
        set.add("d");
        set.add("e");
        set.add("a");
        System.out.println(set);
//        [a, b, c, d, e]
//        set不能添加重复的对象
//        set重写了toString()方法
        Set<String> set1 = new LinkedHashSet<>();
        set1.add("apple");
        set1.add("orange");
        set1.add("banana");
        set1.add("apple");
        System.out.println(set1);

    }
}
