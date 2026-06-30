package edu.hut.zh;

import java.util.Scanner;

public class Test10_FacSum {
    public static void main(String[] args) {


        try (Scanner sc = new Scanner(System.in)) {
            int num = sc.nextInt();
            System.out.println(fac(num));
        }

    }

    public static int fac(int n) {
//        int mul = 1;
//        for (int i = 1; i <= n; i++) {
//            mul = mul * i;
//        }
//        return mul;
//    }
        if (n < 0) {
            System.out.println("negative number");
            return 0;
        } else {
            if (n == 0) {
                return 1;
            }
            return n * fac(n - 1);
        }

    }
}
