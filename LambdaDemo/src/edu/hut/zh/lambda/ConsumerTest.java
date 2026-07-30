package edu.hut.zh.lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerTest {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        Consumer<List<Integer>> consumer = (l) -> {
            for (int i = 0; i < l.size(); i++) {
                l.set(i, l.get(i) + 100);
            }
        };
        consumer.accept(list);
        list.forEach(System.out::println);

    }
}
