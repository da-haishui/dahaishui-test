package edu.hut.zh;

public class Test7_sqrtNum {
    public static void main(String[] args) {
        for (int i = 10; i <= 200; i++) {
            if (isSqrtNum(i)) {
                System.out.print(i + "\t");
            }
        }
    }

    public static boolean isSqrtNum(int num) {
        for (int i = 0; i <= 15; i++) {
            if (i * i == num) {
                return true;
            }
        }
        return false;
    }
}
