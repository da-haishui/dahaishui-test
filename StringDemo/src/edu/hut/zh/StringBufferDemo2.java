package edu.hut.zh;

public class StringBufferDemo2 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("abcbaa");
        System.out.println(sb);
        String temp = sb.toString();
        System.out.println(temp);


//        boolean flag = true;
//        for (int i = 0; i < sb.length() / 2; i++) {
//            if (sb.charAt(i) != sb.charAt(sb.length() - 1 - i)) {
//                flag = false;
//            }
//        }
//        if (flag) {
//            System.out.println(sb + "是回文数");
//        } else {
//            System.out.println(sb + "不是回文数");
//        }
        sb.reverse();
        System.out.println(sb);

        if (sb.toString().equals(temp)) {
            System.out.println("是回文数");
        } else {
            System.out.println("不是回文数");
        }

    }
}
