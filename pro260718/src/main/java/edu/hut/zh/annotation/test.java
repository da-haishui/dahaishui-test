package edu.hut.zh.annotation;

import java.lang.reflect.Field;

public class test {
    public static void validate(Object object) throws IllegalAccessException {
        Class clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();
        for (Field f : fields) {
            f.setAccessible(true);
            if (f.isAnnotationPresent(Range.class)) {
                Range range = f.getAnnotation(Range.class);
                int min = range.min();
                int max = range.max();
                String msg = range.msg();
                Double num = (Double) f.get(object);
                if (num < min || num > max) {
                    throw new RuntimeException(msg);
                }
            }
        }

    }

    public static void main(String[] args) throws IllegalAccessException {
        Product product = new Product();
        product.setPrice(100.0);
        validate(product);


    }
}
