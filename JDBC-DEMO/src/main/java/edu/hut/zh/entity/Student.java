package edu.hut.zh.entity;

import lombok.Data;

import java.sql.Date;


@Data
public class Student {
    private int id;
    private String name;
    private int age;
    private String gender;
    private Date birthday;
    private String email;
    private int class_id;
    private Double score;

}
