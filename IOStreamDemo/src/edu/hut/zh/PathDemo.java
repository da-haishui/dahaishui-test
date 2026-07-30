package edu.hut.zh;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

public class PathDemo {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get(".").toAbsolutePath().normalize();
        System.out.println(path);
        System.out.println(path.getRoot());
        System.out.println(path.resolve("subdir"));

        Stream<Path> list = Files.list(path);
        list.forEach(System.out::println);
    }
}
