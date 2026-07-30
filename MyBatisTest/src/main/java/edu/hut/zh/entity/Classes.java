package edu.hut.zh.entity;

import lombok.Data;

import java.util.List;

@Data
public class Classes {
    private int id;
    private String name;
    private String master;
    private List<Student> students;
}
