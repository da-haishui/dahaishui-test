package edu.hut.zh.task2;

import java.util.ArrayList;
import java.util.List;

public class SortedList {

    public static List<Integer> sort(List<Integer> numberList) {
        //使用冒泡排序 或 选择排序

//        冒泡排序
//        遍历整个数组
        for (int i = 0; i < numberList.size() - 1; i++) {
//            每轮把最大的往后移
            for (int j = 0; j < numberList.size() - i - 1; j++) {
                if (numberList.get(j) > numberList.get(j + 1)) {
                    Integer temp = numberList.get(j);
                    numberList.set(j, numberList.get(j + 1));
                    numberList.set(j + 1, temp);
                }
            }
        }

        return numberList;
    }

    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>(List.of(54, 88, 100, 23, 58, 12, 32));
        List<Integer> newList = SortedList.sort(list1);
        System.out.println(newList);
    }

}