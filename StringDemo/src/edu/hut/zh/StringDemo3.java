package edu.hut.zh;

public class StringDemo3 {
    public static void main(String[] args) {
        String str = "asdfg123456bbb";
        System.out.println(str.indexOf("b"));
        System.out.println(str.lastIndexOf("b"));

        System.out.println("abc".equals("abc"));

        System.out.println("abc".equalsIgnoreCase("ABc"));

        System.out.println(str.substring(1, 4));

        System.out.println(str.replace("asd", "fgh"));
        String str2 = "  abc dalk   mdkll  ";
        System.out.println(str2.trim());

    }
}
