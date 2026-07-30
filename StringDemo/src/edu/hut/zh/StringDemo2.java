package edu.hut.zh;

public class StringDemo2 {
    public static void main(String[] args) {
        String str1 = "abc456JKL";
        str1 = str1.concat("abc");
        System.out.println(str1);

        System.out.println(str1.contains("abc"));

        System.out.println(str1.indexOf("abc"));
    }
}
