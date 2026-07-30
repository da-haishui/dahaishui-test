package edu.hut.zh.Task;

import java.util.*;
import java.util.stream.Collectors;

public class TestUser {
    private static List<User> users = Arrays.asList(
            new User(1, "亚索", "巨神峰", 20, 99, new Date(), Arrays.asList("吹风", "吹笛子", "睡觉")),
            new User(2, "德玛", "德玛西亚", 21, 95, new Date(), Arrays.asList("大保健", "冲锋", "睡觉")),
            new User(3, "光辉", "德玛西亚", 22, 80, new Date(), Arrays.asList("魔法棒", "激光", "睡觉")),
            new User(4, "发条", "黑色玫瑰", 23, 75, new Date(), Arrays.asList("玩球", "上发条")),
            new User(5, "铁男", "黑色玫瑰", 24, 75, new Date(), Arrays.asList("棒子", "小黑屋", "睡觉")),
            new User(6, "提莫", "巨神峰", 25, 70, new Date(), Arrays.asList("种蘑菇", "采蘑菇", "吹笛子")),
            new User(7, "卢锡安", "巨神峰", 26, 60, new Date(), Arrays.asList("双枪", "滑步")),
            new User(8, "卡牌大师", "诺克萨斯", 27, 65, new Date(), Arrays.asList("玩牌", "黄牌")),
            new User(9, "雷克顿", "德玛西亚", 28, 60, new Date(), Arrays.asList("飞顿", "睡觉"))
    );

    public static void main(String[] args) {

//        今日作业：【注意】 每一个题目只能写一行代码
//        1.拿到所有用户的名字集合

        System.out.println("所有用户名字: " + users.stream()
                .map(User::getName)
                .collect(Collectors.toSet()));
//        2.拿到年龄小于25的人的名字集合

        System.out.println("年龄小于25的人的名字: " + users.stream()
                .filter(user -> user.getAge() < 25)
                .map(User::getName)
                .collect(Collectors.toList()));
//        3.根据分数倒排序
        System.out.println("分数倒序排序:");
        users.stream()
                .sorted(Comparator.comparing(user -> user.getScore()))
                .forEach(System.out::println);
//        4.找出hobby含有“睡觉”的所有用户的记录数

        System.out.println("含有“睡觉”的所有用户记录数: " + users.stream()
                .filter(user -> user.getHobby().contains("睡觉")).count());
//        5.拿到来自德玛西亚的用户，根据分数排序，取前两个的名字
        users.stream()
                .filter(user -> user.getAddr().contains("德玛西亚"))
                .sorted(Comparator.comparing(user -> user.getScore()))
                .limit(2)
                .forEach(user -> System.out.println("来自德玛西亚的用户: " + user.getName()));

//        6.计算分数总和
        System.out.println("分数总和:" + users.stream()
                .reduce(0, (sum, user) -> sum += user.getScore(), Integer::sum));
//        7.找出分数最高的人的详细信息
        System.out.println("分数最高的人的详细信息: " + users.stream()
                .max(Comparator.comparing(user -> user.getScore())).get());
//        8.找出最低分数
        System.out.println("最低分数: " + users.stream().min(Comparator.comparing(user -> user.getScore())).get().getScore());
//        9.计算出平均分数
        System.out.println("平均分数: " + users.stream().mapToInt(user -> user.getScore()).average().getAsDouble());
//        10.将所有用户的名字的后面追加-man

        System.out.println("所有用户名字新增man后用户表: " + users.stream().map(user -> new User(user.getId(), user.getName() + "man", user.getAddr(), user.getAge(), user.getScore(), user.getBirth(), user.getHobby())).collect(Collectors.toList()));
//        11.根据分数是否>80进行分组
        System.out.println("分数大于80的人详情: " + users.stream().collect(Collectors.groupingBy(user -> user.getScore() > 80)).get(true));


    }
}
