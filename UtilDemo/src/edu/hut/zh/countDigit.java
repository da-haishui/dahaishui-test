package edu.hut.zh;

import java.util.Scanner;

public class countDigit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("输入一段话:");
        String str = sc.nextLine();

        char[] chars = str.toCharArray();
        int DigitCount = 0;
        int LetterCount = 0;
        int UpperCount = 0;
        int LowerCount = 0;
        int SpaceCount = 0;
//        Character[] charArr = new Character[chars.length];
//        for (int i = 0; i < chars.length; i++) {
//            charArr[i] = chars[i];
//
//        }


//        for (int i = 0; i < chars.length; i++) {
//            if (Character.isDigit(chars[i])) {
//                DigitCount++;
//            }
//            if (Character.isLetter(chars[i])) {
//                LetterCount++;
//            }
//            if (Character.isUpperCase(chars[i])) {
//                UpperCount++;
//
//            }
//            if (Character.isLowerCase(chars[i])) {
//                LowerCount++;
//            }
//            if (Character.isSpaceChar(chars[i])) {
//                SpaceCount++;
//            }
//        }
//        System.out.println("有" + DigitCount + "数字," + LetterCount + "字母," + UpperCount + "大写字母," + LowerCount + "小写字母," + SpaceCount + "空格");

        for (int i = 0; i < chars.length; i++) {
            if (Character.isDigit(str.charAt(i))) {
                DigitCount++;
            }
            if (Character.isLetter(str.charAt(i))) {
                LetterCount++;
            }
            if (Character.isUpperCase(str.charAt(i))) {
                UpperCount++;

            }
            if (Character.isLowerCase(str.charAt(i))) {
                LowerCount++;
            }
            if (Character.isSpaceChar(str.charAt(i))) {
                SpaceCount++;
            }
        }
        System.out.println("有" + DigitCount + "数字," + LetterCount + "字母," + UpperCount + "大写字母," + LowerCount + "小写字母," + SpaceCount + "空格");
    }
}
