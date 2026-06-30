package edu.hut.zh;

public class Test1_2_Print {

    /*
     *  1.2、打印
	    1 2 3 4 5
	    6 7 8 9 10
	    11 12 13 14 15
	    16 17 18 19 20
     *
     *
     * **/
    public static void main(String[] args) {
        for (int i = 1; i < 21; i++) {

            System.out.print(i + "\t");
            if (i % 5 == 0) {
                System.out.println();
            }
        }
    }
}
