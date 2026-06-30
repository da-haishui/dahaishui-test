package edu.hut.zh;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
//        TreeSet测试,自动排序进入的,默认升序
        TreeSet<String> set = new TreeSet<String>();
        set.add("A");
        set.add("C");
        set.add("B");
        System.out.println(set);
        set.add("D");
        TreeSet<Integer> numSet = new TreeSet<>();
        numSet.add(20);
        numSet.add(17);
        numSet.add(33);
        System.out.println(numSet);
    }
}
