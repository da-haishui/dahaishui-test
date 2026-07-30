package edu.hut.zh.Task;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class task3 {
    public static void main(String[] args) {
        LocalDateTime date1 = LocalDateTime.now();
        System.out.println(date1.toString());
        System.out.println(format(date1));
        LocalDateTime date2 = parse(format(date1));
        System.out.println(date2.toString());
        LocalDate date3 = LocalDate.of(2010, 10, 8);
        System.out.println("今年" + getAge(date3) + "岁");
    }

    public static String format(LocalDateTime dt) {
        DateTimeFormatter fomatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return dt.format(fomatter).toString();

    }

    public static LocalDateTime parse(String str) {
        DateTimeFormatter fomatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(str, fomatter);
    }

    public static int getAge(LocalDate birthday) {
        LocalDate now = LocalDate.now();
        Period period = Period.between(birthday, now);
        return period.getYears();
    }
}
