package edu.hut.zh;

import java.util.Arrays;

public class test2_selectSort {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 3, 4, 2, 7, 6, 8};
        selectSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void selectSort(int[] arr) {
        int i, j, temp;
        for (i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (j = i + 1; j < arr.length; j++) {
                if (arr[minIndex] > arr[j]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;

            }
        }
    }
}
