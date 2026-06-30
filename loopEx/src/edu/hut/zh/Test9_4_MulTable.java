package edu.hut.zh;

public class Test9_4_MulTable {
    public static void main(String[] args) {
        for (int i = 1; i < 10; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "*" + i + "=" + i * j + "\t");

            }
            System.out.println();
        }
    }
}
