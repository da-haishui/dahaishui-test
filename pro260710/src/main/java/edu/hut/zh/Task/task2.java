package edu.hut.zh.Task;

import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个字符串: ");
        String str = sc.nextLine();
        countLetters(str);
    }

    public static void countLetters(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.indexOf(str.charAt(i)) == i) {
                int count = 0;
                for (int j = 0; j < str.length(); j++) {
                    if (str.charAt(j) == str.charAt(i)) {
                        count++;
                    }
                }
                System.out.println(str.charAt(i) + "出现 : " + count + "次");
            }
        }
    }
}
