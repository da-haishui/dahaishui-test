package edu.hut.zh;

public class Test14_chickenAndRab {
    public static void main(String[] args) {
//        14、鸡兔同笼：头共30个，脚共70个，问鸡兔各有多少只
        int head = 30;
        int foot = 70;
        int chicken = 0;
        int rab = 0;
        for (int i = 0; i < head; i++) {
            chicken = i;
            rab = 30 - i;
            if (chicken * 2 + rab * 4 == foot) {
                System.out.println("鸡有" + chicken + "只\t" + "兔子有" + rab + "只");
            }
        }

    }
}
