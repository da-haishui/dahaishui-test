package edu.hut.zh;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> array = new ArrayList<Integer>();
        array.add(sc.nextInt());
        array.add(sc.nextInt());
        array.add(sc.nextInt());
        array.add(sc.nextInt());
        array.add(sc.nextInt());
        array.add(sc.nextInt());


        System.out.println(array);
        array.stream()
                .forEach(s -> System.out.print(s + "\t"));
    }
}
