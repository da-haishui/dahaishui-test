package edu.hut.zh.Task;

public class task1 {
    public static void main(String[] args) {
        String str = "上海自来水来自海上";
        System.out.println(str + "是否是回文序列:");
        System.out.println(isPalindromes(str));
    }

    public static boolean isPalindromes(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb = sb.reverse();
        return sb.toString().equals(str);
    }
}
