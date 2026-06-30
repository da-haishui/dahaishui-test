package edu.hut.zh;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
//        HashSet测试
        Set<String> hashSet = new HashSet<String>();
        hashSet.add("a");
        hashSet.add("b");
        hashSet.add("c");
        try {
            System.out.println(hashSet.add("a"));
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        System.out.println(hashSet);
//LinkedSet测试
        LinkedHashSet<String> link = new LinkedHashSet<String>();
        link.add("a");
        link.add("b");
        link.add("c");
        try {
            System.out.println(link.add("a"));
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        System.out.println(link);

    }
}
