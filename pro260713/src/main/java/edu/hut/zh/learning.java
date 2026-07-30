package edu.hut.zh;

import java.util.ArrayList;

public class learning {
    public static void main(String[] args) {
        ArrayList list = new ArrayList<String>();
        list.add("a");
        list.add("b");
        list.add(1);
        System.out.println(list);

        ArrayList<String> list2 = new ArrayList();
        ArrayList<Integer> list3 = new ArrayList();
        System.out.println(list2.getClass());
        System.out.println(list3.getClass());
    }
}
