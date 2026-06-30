package edu.hut.zh;

public class Test11_Monkey {
    public static void main(String[] args) {
        int count = 2;
        while (true) {
            int num = count;
            for (int j = 1; j < 10; j++) {
                num = num / 2 - 1;
            }
            if (num == 1) {
                break;

            }
            count++;

        }
        System.out.println(count);
    }

}
