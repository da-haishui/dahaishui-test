package edu.hut.zh;

import java.util.ArrayList;
import java.util.Comparator;

import static java.util.Collections.*;

public class CollectionsDemo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        list.add("A");
        list.add("E");
        list.add("F");
        list.add("C");
        list.add("B");
        list.add("D");
        list.add("A");
        System.out.println(list);
//        倒序排序
//        list.sort(Comparator.reverseOrder());
//        顺序排序,或者不传
        list.sort(Comparator.naturalOrder());
//        默认排序,但不计大小写
//        list.sort(String.CASE_INSENSITIVE_ORDER);
//        忽略大小写,并且倒序
//        list.sort(String.CASE_INSENSITIVE_ORDER.reversed());
//        反转
//        reverse(list);
//        随机排序
        shuffle(list);
//        找最大
        System.out.println(list);
        System.out.println(max(list));

//        找出现了几次
        System.out.println(frequency(list, "A"));
//        二分查找,返回第一次出现时下标
        System.out.println(binarySearch(list, "E"));
/**
 * 等待测试
 * 线程安全包装	synchronizedXXX(collection)
 * 不可变包装	unmodifiableXXX(collection)
 * 空集合	emptyXXX()
 * 单元素集合	singletonXXX()
 */
    }
}
