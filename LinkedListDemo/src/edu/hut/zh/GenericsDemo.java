package edu.hut.zh;

import java.util.ArrayList;

public class GenericsDemo {
    public static <E> void printList(ArrayList<E> list) {
        for (E e : list) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("a");
        list1.add("b");
        printList(list1);  // E 自动推断为 String


    }
}