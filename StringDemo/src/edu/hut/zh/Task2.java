package edu.hut.zh;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("输入一段字符串:");
        String str = sc.nextLine();
        String newStr = new String();

        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {

            if (i == str.indexOf(str.charAt(i))) {
                newStr += str.charAt(i);
                stringBuilder.append(str.charAt(i));
            } else {
                continue;
            }
        }
        System.out.println(newStr);
    }
}
