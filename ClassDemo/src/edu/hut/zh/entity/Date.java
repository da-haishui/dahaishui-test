package edu.hut.zh.entity;

public class Date {
    private int year;
    private int month;
    private int day;

    public Date() {
    }

    public Date(int year, int month, int day) {
        this.year = year;
        if (month < 1 || month > 12) {
            System.out.println("月份必须为1-12之间的数字");
        } else {
            this.month = month;
        }
        if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) {
            if (day < 1 || day > 31) {
                System.out.println("日期错误,必须为1-31之间的数字");
            } else {
                this.day = day;
            }
        } else if (month == 2) {
            if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
                if (day < 1 || day > 29) {
                    System.out.println("日期错误,必须在1-29之间");
                } else {
                    this.day = day;
                }
            } else {
                if (day < 1 || day > 28) {
                    System.out.println("日期错误,必须在1-29之间");
                } else {
                    this.day = day;
                }
            }
        } else {
            if (day < 1 || day > 30) {
                System.out.println("日期错误,必须在1-30之间");
            } else {
                this.day = day;
            }
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        if (month < 1 || month > 12) {
            System.out.println("月份必须为1-12之间的数字");
        } else {
            this.month = month;
        }
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) {
            if (day < 1 || day > 31) {
                System.out.println("日期错误,必须为1-31之间的数字");
            } else {
                this.day = day;
            }
        } else if (month == 2) {
            if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
                if (day < 1 || day > 29) {
                    System.out.println("日期错误,必须在1-29之间");
                } else {
                    this.day = day;
                }
            } else {
                if (day < 1 || day > 28) {
                    System.out.println("日期错误,必须在1-29之间");
                } else {
                    this.day = day;
                }
            }
        } else {
            if (day < 1 || day > 30) {
                System.out.println("日期错误,必须在1-30之间");
            } else {
                this.day = day;
            }
        }
    }

    @Override
    public String toString() {
        return "Date{" +
                "year=" + year +
                ", month=" + month +
                ", day=" + day +
                '}';
    }

    public String format(int year, int month, int day) {
        return year + "-" + month + "-" + day;
    }

}
