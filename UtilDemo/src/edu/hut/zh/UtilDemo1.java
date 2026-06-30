package edu.hut.zh;

public class UtilDemo1 {
    public static void main(String[] args) {
//        包装类即基本数据类型的对象版本
//        自动装箱
//        Integer num = new Integer("100");
//        尝试用parseInt方法转为int类型再自动装箱
//        Integer num = new Integer(Integer.parseInt("100"));

//        Integer num = 100;
        Integer num = Integer.valueOf(100);
//        相当于 Integer num = Integer.valueOf(100);
        System.out.println(num);
        System.out.println(num.getClass());


//        toString 是static方法,所以直接由类调用
        System.out.println(Integer.toString(num));
        System.out.println((Integer.toString(num)).getClass());

        Integer num1 = Integer.parseInt("100");
        Integer num2 = Integer.parseInt("100");

        //compareTo不是static方法,由对象调用
//        compareTo 如果当前对象小于参数对象返回负数,等于返回0,大于返回1;
        System.out.println(num2.compareTo(num1));
        Integer.parseInt("123");

    }
}
