package edu.hut.zh;

public class StringDemo4 {
    public static void main(String[] args) {
        String str1 = "adjak  mklj  112 dadw54 dawd";
        System.out.println(str1.replace(" ", ""));

        StringBuilder sb = new StringBuilder();
        int sum = 0;
        int count = 0;
        for (int i = 0; i < str1.length(); i++) {
            if (Character.isDigit(str1.charAt(i))) {
//方法一,字符转字符串再转数字
                sum += Integer.parseInt(Character.toString(str1.charAt(i)));
//                方法二,-'0';
//                sum += str1.charAt(i) - '0';
//                System.out.println(str1.charAt(i));
            }
            if (Character.isLetter(str1.charAt(i))) {
                sb.append(str1.charAt(i));
                count++;
            }
        }
        String str2 = sb.toString();
        System.out.println(str2);
        System.out.println(sum);

        System.out.println(count);
        char[] chars = new char[count];
        int newCount = 0;
        for (int i = 0; i < str1.length(); i++) {
            if (Character.isLetter(str1.charAt(i))) {
                chars[newCount++] = str1.charAt(i);
            }
        }
        String str3 = String.valueOf(chars);
        System.out.println(str3);

    }
}
