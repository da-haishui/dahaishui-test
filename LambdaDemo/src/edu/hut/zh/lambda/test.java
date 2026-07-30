package edu.hut.zh.lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class test {
    public static void main(String[] args) {

        Function<List<String>, Boolean> fun = (list) -> {
            Boolean flag[] = {false};
            // 是否包含 ss
            list.forEach(ele -> {
                flag[0] = ele.indexOf("ss") != -1 ? true : false;
            });
            return flag[0];
        };

        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("Ad");
// true or false
        System.out.println(fun.apply(list));
    }
}
