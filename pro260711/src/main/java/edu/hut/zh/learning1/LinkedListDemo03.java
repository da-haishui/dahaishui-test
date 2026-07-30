package edu.hut.zh.learning1;

import java.util.LinkedList;

public class LinkedListDemo03 {
    public static void main(String[] args) {
//        新建一个栈
        LinkedList<String> stack = new LinkedList<String>();
//        栈通过push添加元素
        stack.push("a");
        stack.push("b");
        stack.push("c");
//      打印栈查看内容,先进后出
        System.out.println(stack);
//peek()依旧是查看元素但不出栈
        System.out.println(stack.peek());
        System.out.println(stack);
//        pop()出栈并返回出栈的元素
        System.out.println(stack.pop());
        System.out.println(stack);

    }
}
