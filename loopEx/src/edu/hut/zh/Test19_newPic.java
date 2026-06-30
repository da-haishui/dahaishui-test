package edu.hut.zh;

import org.w3c.dom.ls.LSOutput;

import static java.lang.Math.abs;

public class Test19_newPic {
    public static void main(String[] args) {
        graph(15);
    }

    public static void graph(int nums) {

//        for (int i = 1; i <= (nums + 1) / 2; i++) {
        for (int i = 1; i <= nums; i++) {
//尝试打印空心三角形,加一行判断,,最长行打全部
            if (i == (nums + 1) / 2) {

                for (int j = 0; j < nums; j++) {
                    System.out.print("*");
                }
                System.out.println();
                continue;
            }
//            打印空格
            for (int j = 1; j <= abs(i - (nums + 1) / 2); j++) {
                System.out.print(" ");
            }
//            打印星星
            for (int j = 1; j <= nums - (abs(i - (nums + 1) / 2) * 2); j++) {
//                只有第一个和最后一个字符是*,其他是空格
                if (j == 1) {
                    System.out.print("*");
                } else if (j == nums - (abs(i - (nums + 1) / 2) * 2)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
}
