package edu.hut.zh;

import java.util.LinkedList;

public class StackAndQueueDemo {
    public static void main(String[] args) {

//        栈Stack）—— 后进先出（LIFO）
        System.out.println("栈Stack）—— 后进先出（LIFO）");
        LinkedList<String> stack = new LinkedList<String>();
        stack.push("a");
        stack.push("b");
        stack.push("c");
        stack.push("a");
        stack.push("b");
        stack.push("c");
//        入栈,后进的元素在前面
        System.out.println(stack);
//        出栈,后进的元素先出
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
//        peek 查看栈顶元素 但不取出来
        System.out.println(stack.peek());
//        队列（Queue）—— 先进先出（FIFO）
        System.out.println("队列（Queue）—— 先进先出（FIFO）");
        LinkedList<String> queue = new LinkedList<>();
        queue.offer("a");
        queue.offer("b");
        queue.offer("c");
        queue.offer("a");
        queue.offer("b");
        queue.offer("c");
//        入队,先进的元素在最前面
        System.out.println(queue);
//        System.out.println(queue.pop());
//        System.out.println(queue.pop());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.peek());

    }
}
