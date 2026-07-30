package edu.hut.zh.lambda;

import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.function.Supplier;

public class SupplierTest {
    public static void main(String[] args) {

//        DateTimeFormatter.ofPattern();
        Supplier<Date> supplier = () -> new Date();
        System.out.println(supplier.get());
    }
}
