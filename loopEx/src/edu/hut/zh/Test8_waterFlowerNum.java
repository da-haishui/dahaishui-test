package edu.hut.zh;

public class Test8_waterFlowerNum {
    public static void main(String[] args) {
        for (int i = 100; i <= 999; i++) {
            if (isWaterFlowerNum(i)) {
                System.out.println(i);
            }
        }
    }

    public static boolean isWaterFlowerNum(int num) {
        int onesDigit = num % 10;
        int tensDigits = (num / 10) % 10;
        int hundredsDigit = num / 100;
//        System.out.println(onesDigit + "\t" + tensDigits + "\t" + hundredsDigit);
        if (onesDigit * onesDigit * onesDigit + tensDigits * tensDigits * tensDigits + hundredsDigit * hundredsDigit * hundredsDigit == num) {
            return true;
        } else {
            return false;
        }


    }
}

