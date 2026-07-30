package edu.hut.zh.learning1;

import java.util.Date;

public class DateDemo {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println(date);
        System.out.println(date.toLocaleString());
        Date date2 = new Date(1999 - 1900, 10, 11);
        System.out.println(date2.toLocaleString());

        System.out.println((date.getTime() - date2.getTime()) / 1000 / 60 / 60 / 24);
        Date date3 = new Date();
        date3.setTime(145631456L);
        System.out.println(date3);
    }
}
