package edu.hut.zh;

public class Test16_perNum {
    public static void main(String[] args) {
//        16、输出1~1000之间的完数(所有因子的和等于本身)，例如6=1+2+3
        for (int i = 1; i < 1001; i++) {
            if (i == factorNum(i)) {
                System.out.println(i);
            }
        }

    }

    public static int factorNum(int num) {
        int sum = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }
        return sum;
    }
}
