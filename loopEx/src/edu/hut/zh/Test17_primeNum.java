package edu.hut.zh;

public class Test17_primeNum {
    public static void main(String[] args) {
//        17、输出10~100之间的素数（只能被1和自身整除的），例如7,11,29
        for (int i = 10; i < 100; i++) {
            if (isPrime(i)) {
                System.out.println(i);
            }
        }

    }

    public static boolean isPrime(int num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
