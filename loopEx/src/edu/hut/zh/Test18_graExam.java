package edu.hut.zh;

import static java.lang.Math.abs;

public class Test18_graExam {
    public static void main(String[] args) {
        /*  18、输出形状： 5*5 空心

做一下形状：
@@@@@*
@@@@***
@@@*****
@@*******
@*********
**/
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i + 1; j++) {
                System.out.print("@");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

/*
#########*
########**
#######***
######****
#####*****
####******
###*******
##********
#*********
**/
        System.out.println();

        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9 - i + 1; j++) {
                System.out.print("#");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        /*
*********
#*******#
##*****##
###***###
####*####
**/
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i - 1; j++) {
                System.out.print("#");
            }
            for (int j = 1; j <= 11 - 2 * i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= i - 1; j++) {
                System.out.print("#");
            }
            System.out.println();
        }


        /*
         *
         ***
         *****
         *******
         *****
         ***
         *
         **/
        graph(11);

    }

    public static void graph(int nums) {
        for (int i = 1; i <= nums; i++) {
            for (int j = 1; j <= abs(i - (nums + 1) / 2); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= nums - (abs(i - (nums + 1) / 2) * 2); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
