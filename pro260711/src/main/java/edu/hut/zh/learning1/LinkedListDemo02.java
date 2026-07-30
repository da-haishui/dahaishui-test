package edu.hut.zh.learning1;

import java.util.LinkedList;

public class LinkedListDemo02 {
    public static void main(String[] args) {
//        创建一个队列
        LinkedList<String> queue = new LinkedList<String>();
//        队列用offer添加元素
        queue.offer("a");
        queue.offer("b");
        queue.offer("c");
//        peek()方法只查看不出队列
        System.out.println(queue.peek());
        System.out.println(queue);
//        poll()方法出队列并返回该值
        System.out.println(queue.poll());
        System.out.println(queue);

    }
}
