package edu.hut.zh;

public class Test2_Sum {
    public static void main(String[] args) {
//        2、求1～100的累计和
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println(sum);
    }
}
