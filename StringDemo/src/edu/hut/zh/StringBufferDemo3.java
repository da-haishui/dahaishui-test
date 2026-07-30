package edu.hut.zh;

public class StringBufferDemo3 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        sb.append("aaabbc");
        int count = 0;
        for (int i = 0; i < sb.length(); i++) {
            if (i != sb.indexOf(sb.charAt(i) + "") && i == sb.lastIndexOf(sb.charAt(i) + "")) {
                count++;
            }

        }
        System.out.println(count);
    }
}
