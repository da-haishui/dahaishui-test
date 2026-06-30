package edu.hut.zh;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个半径: ");
        int r = sc.nextInt();
        System.out.println("该圆的半径是:" + 3.14 * r * r);
        System.out.println("请输入数1:");
        int num1 = sc.nextInt();
        System.out.println("请输入数2:");
        int num2 = sc.nextInt();
        System.out.println("num1+num2=" + num1 + num2);
        System.out.println("num1-num2=" + num1 - num2);

        System.out.println("num1*num2=" + num1 * num2);
        System.out.println("num1/num2=" + num1 / num2);
        System.out.println("num1%num2=" + num1 % num2);
    }
}
