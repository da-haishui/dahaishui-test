package edu.hut.zh;

public class Test6_Fib {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.print(fib(i) + "\t");
        }

    }

    public static int fib(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 1;
        }
        return fib(n - 2) + fib(n - 1);
    }
}
