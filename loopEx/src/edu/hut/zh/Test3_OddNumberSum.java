package edu.hut.zh;

public class Test3_OddNumberSum {
    public static void main(String[] args) {
//        3、求1-100之内所有奇数和

        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                continue;
            }
            sum += i;
        }
        System.out.println(sum);
    }
}
