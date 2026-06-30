package edu.hut.zh;

public class Test13_dontHaveSame {
    public static void main(String[] args) {
        for (int i = 1; i < 5; i++) {
            for (int j = 1; j < 5; j++) {
                for (int k = 1; k < 5; k++) {
                    if (i != j && i != k && j != k) {

                        System.out.println("三位数:" + (i * 100 + j * 10 + k));
                    }
                }
            }
        }
    }
}
