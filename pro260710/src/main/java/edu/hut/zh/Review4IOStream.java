package edu.hut.zh;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Review4IOStream {
    public static void main(String[] args) {

        Path path = Path.of("poetry.txt");
        List<String> strings = null;
        try {
            strings = Files.readAllLines(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
        strings.forEach(System.out::println);
        Path path2 = Path.of("poetry2.txt");
        try {
            Files.write(path2, strings);
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}
