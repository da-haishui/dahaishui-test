package edu.hut.zh.learning1;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("A");
        list.remove("A");
        System.out.println(list);

//        list.add("python");
//
//        System.out.println("list:" + list);
//        System.out.println("list元素个数:" + list.size());
//        System.out.println("list中是否含有python: " + list.contains("python"));
//        Iterator<String> iterator = list.iterator();
//        while (iterator.hasNext()) {
//            System.out.print(iterator.next() + "\t");
//        }
//        list.forEach(System.out::print);
//        System.out.println();
//        for (String str : list) {
//            System.out.print(str + "\t");
//        }

    }
}
