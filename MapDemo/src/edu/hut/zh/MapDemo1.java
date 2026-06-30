package edu.hut.zh;

import java.util.HashMap;
import java.util.Map;

public class MapDemo1 {
    public static void main(String[] args) {
//        学习map
//        发现:1.是从头结点添加内容
        Map<String, Integer> map = new HashMap();
//        增
//        两次用put,键一样都是apple,后面的数据会覆盖前面
//        先put在putIfAbsent,后面这条是先判断键是否存在,存在就不添加,不存在才添加
        map.put("apple", 5);
        map.putIfAbsent("apple", 3);
        System.out.println(map);

//        删
        map.put("orange", 5);
        System.out.println(map);
//        指定键删除
//        map.remove("apple");
//        清空全部
//        map.clear();
        System.out.println(map);


//        查
//get语句按键来查返回值
        System.out.println(map.get("apple"));
//        getOrDefaullt,查到返回值,没查到返回默认值
        System.out.println(map.getOrDefault("watermelon", 0));
//        查看是否有该键,返回布尔类型
        System.out.println(map.containsKey("apple"));
//        查看是否含有值,返回布尔
        System.out.println(map.containsValue("3"));
//        是否为空
        System.out.println(map.isEmpty());
//        存了多少键值对
        System.out.println(map.size());
    }
}
