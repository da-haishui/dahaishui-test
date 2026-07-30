package edu.hut.zh.learning1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LocatDateDemo {
    public static void main(String[] args) {
//        获取当前日期
        LocalDate date = LocalDate.now();
        System.out.println(date);
//        格式设置为yyyy.MM.dd
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd");
//        将date转为formatter的格式，并用date2接住
        String date2 = date.format(formatter);
        System.out.println(date2);
//        将字符串类型转换为日期类型，注意类型得是formatter的类型
        LocalDate date3 = LocalDate.parse("2026.07.10", formatter);
        System.out.println(date3);

        date.getDayOfWeek().toString();
    }

}
