package edu.hut.zh;

public class Test9_2_loopPrint {
    public static void main(String[] args) {
        //打印9*9的星星
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

// 打印类似三角形区域的星星
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
