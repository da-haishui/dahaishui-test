package edu.hut.zh.task4;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class ListPerformanceComparator {

    public static void comparePerformance(int dataSize) {
        System.out.println("数据量: " + dataSize);
        System.out.println("======================================");

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // 1. 在末尾添加元素
        long arrayListTime1 = testAddToEnd(arrayList, dataSize);
        long linkedListTime1 = testAddToEnd(linkedList, dataSize);
        System.out.printf("末尾添加元素: ArrayList=%d ns, LinkedList=%d ns\n",
                arrayListTime1, linkedListTime1);

        // 清空列表重新测试
        arrayList.clear();
        linkedList.clear();

        // 2. 在开头添加元素
        long arrayListTime2 = testAddToStart(arrayList, dataSize);
        long linkedListTime2 = testAddToStart(linkedList, dataSize);
        System.out.printf("开头添加元素: ArrayList=%d ns, LinkedList=%d ns\n",
                arrayListTime2, linkedListTime2);

        // 重新填充列表用于后续测试
        arrayList.clear();
        linkedList.clear();
        for (int i = 0; i < dataSize; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        // 3. 在中间插入元素
        long arrayListTime3 = testInsertInMiddle(arrayList, dataSize / 10);
        long linkedListTime3 = testInsertInMiddle(linkedList, dataSize / 10);
        System.out.printf("中间插入元素: ArrayList=%d ns, LinkedList=%d ns\n",
                arrayListTime3, linkedListTime3);

        // 4. 随机访问元素
        long arrayListTime4 = testRandomAccess(arrayList, dataSize);
        long linkedListTime4 = testRandomAccess(linkedList, dataSize);
        System.out.printf("随机访问元素: ArrayList=%d ns, LinkedList=%d ns\n",
                arrayListTime4, linkedListTime4);

        // 5. 删除开头元素
        long arrayListTime5 = testRemoveFromStart(arrayList, dataSize / 10);
        long linkedListTime5 = testRemoveFromStart(linkedList, dataSize / 10);
        System.out.printf("删除开头元素: ArrayList=%d ns, LinkedList=%d ns\n",
                arrayListTime5, linkedListTime5);

        // 6. 删除末尾元素
        long arrayListTime6 = testRemoveFromEnd(arrayList, dataSize / 10);
        long linkedListTime6 = testRemoveFromEnd(linkedList, dataSize / 10);
        System.out.printf("删除末尾元素: ArrayList=%d ns, LinkedList=%d ns\n",
                arrayListTime6, linkedListTime6);

        // 7. 删除中间元素
        long arrayListTime7 = testRemoveFromMiddle(arrayList, dataSize / 10);
        long linkedListTime7 = testRemoveFromMiddle(linkedList, dataSize / 10);
        System.out.printf("删除中间元素: ArrayList=%d ns, LinkedList=%d ns\n",
                arrayListTime7, linkedListTime7);
    }

    private static long testAddToEnd(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.add(i);
        }
        return System.nanoTime() - startTime;
    }

    private static long testAddToStart(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.add(0, i);
        }
        return System.nanoTime() - startTime;
    }

    private static long testInsertInMiddle(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.add(list.size() / 2, i);
        }
        return System.nanoTime() - startTime;
    }

    private static long testRandomAccess(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            int index = random.nextInt(list.size());
            int value = list.get(index);
        }
        return System.nanoTime() - startTime;
    }

    private static long testRemoveFromStart(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count && !list.isEmpty(); i++) {
            list.remove(0);
        }
        return System.nanoTime() - startTime;
    }

    private static long testRemoveFromEnd(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count && !list.isEmpty(); i++) {
            list.remove(list.size() - 1);
        }
        return System.nanoTime() - startTime;
    }

    private static long testRemoveFromMiddle(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count && list.size() > 1; i++) {
            list.remove(list.size() / 2);
        }
        return System.nanoTime() - startTime;
    }

    public static void main(String[] args) {
        comparePerformance(100000);
    }
}