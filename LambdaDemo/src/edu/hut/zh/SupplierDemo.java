package edu.hut.zh;

import java.util.function.Supplier;

public class SupplierDemo {
    public static void main(String[] args) {
//        Supplier的特点是无参有返,它不需要传入参数,但有返回值
//        Supplier的抽象方法是get();

        Supplier<String> supplier = () -> "Hello World";
        System.out.println(supplier.get());
    }
}
