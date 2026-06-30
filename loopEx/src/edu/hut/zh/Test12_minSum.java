package edu.hut.zh;

public class Test12_minSum {
    public static void main(String[] args) {
//        12、有两个正整数a和b，已知a*b=2048，求a、b各为何值时，a+b的值最小

//        思路,暴力枚举 每种组合都试试
        int bestA = 1;
        int b;
        int min = 2049;
        for (int a = 1; a < 2048; a++) {
            b = 2048 / a;
//            再算a*b是否等于2048,防止b算出来有小数但去除了小数
            if (a * b != 2048) {
                continue;
            }
            if (a + b < min) {
                min = a + b;
                bestA = a;

            }
        }
        System.out.println("a:" + bestA + "\nMIN:" + min);

    }
}
