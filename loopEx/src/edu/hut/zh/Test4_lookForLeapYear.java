package edu.hut.zh;

public class Test4_lookForLeapYear {


    public static void main(String[] args) {
//        4、输出1900年到2100年所有的闰年（能被4整除且不能100整除，或者能被400整除，例如：1900不是闰年 2000是闰年）//，每行输出4个年份
        int count = 0;
        for (int i = 1990; i <= 2100; i++) {
            if ((i % 4 == 0 && i % 100 != 0) || (i % 400 == 0)) {
                System.out.print(i + "\t");
                count++;
                if (count % 4 == 0) {
                    System.out.println();
                }

            }
        }
    }
}
