package edu.hut.zh;

public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("abcs");
        System.out.println("初始容量:" + sb.capacity());
        sb.append("12345678901234567");
        System.out.println("当前容量" + sb.capacity());
        System.out.println(sb);
        System.out.println(sb.length());
        System.out.println(sb.charAt(0));
        System.out.println(sb.indexOf("9"));


    }
}
