package edu.hut.zh;

public class DefineExcDemo {

    public static void main(String[] args) {
        try {
            Person person = new Person("AA", 10);
            System.out.println("success");
        } catch (AgeOutOfBoundsException e) {
            System.out.println("年龄错误");
        } finally {
            System.out.println("finally");
        }
        try {
            Person person = new Person("BB", 290);
            System.out.println("success");
        } catch (AgeOutOfBoundsException e) {
            System.out.println("年龄错误");
        } finally {
            System.out.println("finally");
        }

    }


    //定义一个异常,继承自Exception


}
