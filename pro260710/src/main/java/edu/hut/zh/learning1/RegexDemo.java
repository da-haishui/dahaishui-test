package edu.hut.zh.learning1;

public class RegexDemo {
    public static void main(String[] args) {

        String regexQQ = "[1-9]{1}[0-9]{4,9}";
        System.out.println("1424452".matches(regexQQ));
        String regexPhone = "[1]{1}[3-9]{1}[0-9]{9}";
        System.out.println("13544521112".matches(regexPhone));

    }
}
