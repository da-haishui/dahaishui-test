package edu.hut.zh;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Review3IOStream {
    public static void main(String[] args) {
        List<?> list = null;
        try {
            list = Files.readAllLines(Path.of("poetry.txt"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        list.forEach(System.out::println);

    }
}
