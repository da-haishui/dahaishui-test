package edu.hut.zh;

public class Test5_special_Num {
    public static void main(String[] args) {
//        5、1-100之内能被3整除，并且个位数是6
        for (int i = 0; i < 100; i++) {
            if (i % 3 == 0 && i % 10 == 6) {
                System.out.println(i + "\t");
            }
        }
    }
}
