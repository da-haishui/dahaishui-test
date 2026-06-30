package edu.hut.zh;

public class Test9_3_loopPrintMul {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("1*1=1" + "\t");

            }
            System.out.println();
        }
    }
}
