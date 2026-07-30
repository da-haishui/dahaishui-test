package edu.hut.zh;

import edu.hut.zh.entity.Student;
import edu.hut.zh.entity.Table;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.stream.Stream;

public class AnnotationsDemo {
    public static void main(String[] args) throws IOException {
        Class<?> clazz = Student.class;
        if (clazz.isAnnotationPresent(Table.class)) {
            Table table = clazz.getAnnotation(Table.class);
            System.out.println(table.getClass());
        }
    }

}
