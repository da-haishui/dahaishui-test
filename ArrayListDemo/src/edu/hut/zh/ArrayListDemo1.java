package edu.hut.zh;

import java.util.ArrayList;

public class ArrayListDemo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add(0, "A");
        list.remove(3);
        System.out.println(list.size());
        System.out.println(list);
    }
}
