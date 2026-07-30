package edu.hut.zh;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("输入一个邮箱");
//        String str = sc.nextLine();
        String[] strs = new String[]{
                "asdf@qq",
                "asdf.qq",
                "asdf@@aa.com",
                "@qafd.com",
                "asd@.com",
                "asd@qq.com",
                "asd@163.com",
                "asd@126.com",
        };
        for (String str : strs) {
            isEmail(str);
        }


    }

    public static void isEmail(String str) {
        int AtIndex = str.indexOf("@");
        int AtLastIndex = str.lastIndexOf("@");
        int PointIndex = str.indexOf(".");
        int PointLastIndex = str.lastIndexOf(".");
        if (AtIndex != -1 && PointIndex != -1) {
            System.out.print("符合条件一 ");
            if (AtIndex == AtLastIndex && PointIndex == PointLastIndex) {
                System.out.print(",符合条件二 ");
                if (AtIndex != 0 && (AtLastIndex != str.length() - 1) && PointIndex != 0 && PointLastIndex != str.length() - 1) {
                    System.out.print(",符合条件三 ");
                    if (AtIndex < PointIndex && Math.abs(AtIndex - PointIndex) != 1) {
                        System.out.print(",符合条件四," + str + "是合法邮箱");
                        if (str.substring(AtIndex + 1, PointIndex).equals("126") || str.substring(AtIndex + 1, PointIndex).equals("163")) {
                            System.out.println("且" + str + "是网易邮箱");
                        } else {
                            System.out.println(str + "不是网易邮箱");
                        }
                    } else {
                        System.out.println(str + "不是合法邮箱");
                    }
                } else {
                    System.out.println(str + "不是合法邮箱");
                }
            } else {
                System.out.println(str + "不是合法邮箱");
            }
        } else {
            System.out.println(str + "不是合法邮箱");
        }
   
    }
}
