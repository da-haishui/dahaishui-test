package edu.hut.zh;

public class Test15_buyChicken {
    public static void main(String[] args) {
//        15、百元买百鸡：公鸡5元每只，母鸡3元每只，小鸡0.5元每只，100元买100只鸡，问各买多少只
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 33; j++) {
                int k = 100 - i - j;
                if (i * 5 + j * 3 + k * 0.5 == 100) {
                    System.out.println("公鸡" + i + "只,母鸡" + j + "只,小鸡" + k + "只");
                }
            }
        }

    }
}
