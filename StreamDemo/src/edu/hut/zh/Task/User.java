package edu.hut.zh.Task;

import java.util.Date;
import java.util.List;

public class User {
    private Integer id;
    private String name;
    private String addr;
    private Integer age;
    private Integer score;
    private Date birth;
    private List<String> hobby;

    public User() {
    }

    public User(Integer id, String name, String addr, Integer age, Integer score, Date birth, List<String> hobby) {
        this.id = id;
        this.name = name;
        this.addr = addr;
        this.age = age;
        this.score = score;
        this.birth = birth;
        this.hobby = hobby;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Date getBirth() {
        return birth;
    }

    public void setBirth(Date birth) {
        this.birth = birth;
    }

    public List<String> getHobby() {
        return hobby;
    }

    public void setHobby(List<String> hobby) {
        this.hobby = hobby;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", addr='" + addr + '\'' +
                ", age=" + age +
                ", score=" + score +
                ", birth=" + birth +
                ", hobby=" + hobby +
                '}';
    }
}
