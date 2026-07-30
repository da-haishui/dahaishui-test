package edu.hut.zh.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    private int age;
    private Map<String, Double> scores;
    private transient String password;

    public Student() {
    }

    public Student(String id, String name, int age, Map<String, Double> score) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.scores = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Map<String, Double> getScores() {
        return scores;
    }

    public void setScores(Map<String, Double> score) {
        this.scores.putAll(score);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", score=" + scores +
                '}';
    }
}
