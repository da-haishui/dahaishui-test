package edu.hut.zh;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String str = sc.nextLine();
        char ch = str.charAt(0);
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) > ch) {
                ch = str.charAt(i);
            }

        }
        System.out.println("字符串" + str + "中最大值为:" + ch);
    }
}
