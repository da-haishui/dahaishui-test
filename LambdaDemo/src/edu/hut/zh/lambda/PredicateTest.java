package edu.hut.zh.lambda;

import java.util.function.Predicate;

public class PredicateTest {
    public static void main(String[] args) {

        Predicate<Integer> predicate = (integer) -> {
//            if (integer % 2 == 0) {
//                return true;
//            } else {
//                return false;
//            }

            return integer % 2 == 0 ? true : false;
        };
        System.out.println(predicate.test(5));
    }
}
