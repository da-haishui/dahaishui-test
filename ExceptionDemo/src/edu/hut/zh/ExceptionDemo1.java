package edu.hut.zh;

public class ExceptionDemo1 {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5};

        try {
            int value = getValue(arr, 5);
            System.out.println(value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组越界...");
            System.out.println(e.getMessage());
            System.out.println(e.toString());
//            e.printStackTrace();
        } catch (ArithmeticException e) {

        } finally {
            System.out.println("exit ");
        }


    }

    public static int getValue(int[] arr, int num) {

        if (num < 0 || num >= arr.length) {
            throw new ArrayIndexOutOfBoundsException("数组越界");
        }

        int value = arr[num];
        return value;

    }
}
