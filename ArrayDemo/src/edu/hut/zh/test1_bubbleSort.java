package edu.hut.zh;

import java.util.Arrays;

public class test1_bubbleSort {
    public static void main(String[] args) {

        int[] arr = new int[]{1, 3, 4, 2, 7, 6, 8};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void bubbleSort(int[] arr) {
//        循环n-1次,相当于每次把最大的数冒泡到后面,当n-1个数字确定位置了,最后一个自然也确定了
        for (int i = 0; i < arr.length - 1; i++) {
//            后面i个元素已经放好了,就不用再去比较了
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

        }
    }
}
