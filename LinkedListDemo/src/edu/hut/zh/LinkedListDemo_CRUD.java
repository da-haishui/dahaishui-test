package edu.hut.zh;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo_CRUD {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        LinkedList<String> list1 = new LinkedList<String>();
        for (int i = 0; i < 100; i++) {
            list1.addLast("" + i);
        }
        //        添加元素测试
        list.add("a");
        list.add("b");
//        在头部添加元素
        list.addFirst("c");
//        在尾部添加元素
        list.addLast("d");
//        在指定位置添加元素
        list.add(2, "e");
//        可知,打印出来和ArrayList没区别,样式上
        System.out.println(list);
        System.out.println(list.getClass());


        System.out.println("===============");
        System.out.println("删除元素测试");
//        删除元素测试
//        删除第一个元素
//        list.removeFirst();
//          删除位置为1的元素,注意,LinkedList为链表结构,没有索引
//        list.remove(1);
//        remove填字符串,需要遍历
        list.remove("e");
        System.out.println(list);
//        如下,单引号引入字符,输入的是整数97,移除了97,引出隐式转换问题,char转int
//        list1.remove('a');
        System.out.println(list1);
        System.out.println("===========");
//        修改元素测试
        System.out.println("修改元素测试");
        list.set(2, "c");
        System.out.println(list);
        System.out.println("==========");
        System.out.println("查找元素测试");
//        查找元素测试
//        查找第一个元素
        System.out.println(list.getFirst());
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.getLast());
//其他方法
        System.out.println("=========");
        System.out.println("其他方法");
//        链表长度
        System.out.println(list.size());
//        复习for循环之增强for
        for (String s : list) {
            System.out.print(s + "\t");
        }
        System.out.println();
//        学习迭代器
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + "\t");
        }

    }
}
