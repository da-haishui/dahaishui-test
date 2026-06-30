package edu.hut.zh;

public class ExceptionDemo2 {
    public static void main(String[] args) {
        String s = null;
//        空指针异常
        try {
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("空指针异常");
        }
//        算术异常
        try {
            int num = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("被除数不能为0");
        }
//        数组越界异常
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        try {
            System.out.println(arr[arr.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组越界");
        }
//        类型转换异常
//        编译时异常,编译都过不了,无法catch异常
//        try {
//            String str = "aaa";
//            System.out.println((int) str);
//
//        } catch (ClassCastException e) {
//            System.out.println("类型转换异常");
//        }
        try {
            Object str = "aaa";
            System.out.println((int) str);

        } catch (ClassCastException e) {
            System.out.println("类型转换异常");
        }

    }
}
