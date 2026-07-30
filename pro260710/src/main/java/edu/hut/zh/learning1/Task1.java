package edu.hut.zh.learning1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter date: ");
        String dateString = scanner.nextLine();
        LocalDate date = LocalDate.parse(dateString, formatter);
        System.out.println("输入年限");
        int year = scanner.nextInt();
        LocalDate date2 = hetong(date, year);
        System.out.println(date);
    }

    public static LocalDate hetong(LocalDate date, int year) {
        LocalDate date2 = null;
        date2 = date.plusYears(year).minusMonths(1);
        if (date2.getDayOfWeek().toString().equalsIgnoreCase("Saturday")) {
            return date2.plusDays(2);
        } else if (date2.getDayOfWeek().toString().equalsIgnoreCase("Sunday")) {
            return date2.plusDays(1);
        } else {
            return date2;
        }

    }
}
