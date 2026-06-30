package edu.hut.zh;

import java.util.Iterator;
import java.util.LinkedList;

public class IteratorDemo {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String s = it.next();
            System.out.println(s);
            if (s.equals("c")) {
                it.remove();
                System.out.println("删除了c");
            }
        }
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String a = it2.next();
            System.out.println(a);

        }

    }
}
