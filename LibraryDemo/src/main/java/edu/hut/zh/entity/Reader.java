package edu.hut.zh.entity;

import java.util.Date;

public class Reader {

    private Integer id;                 // 读者ID
    private String readerNo;            // 读者证号
    private String name;                // 姓名
    private Integer gender;             // 性别: 0-未知, 1-男, 2-女
    private String phone;               // 手机号
    private String email;               // 邮箱
    private String address;             // 地址
    private Date registerDate;          // 注册日期
    private Integer status;             // 状态: 0-冻结, 1-正常
    private Date createTime;

    public Reader() {
    }

    public Reader(Integer id, String readerNo, Date createTime, Integer status, Date registerDate, String address, String email, String phone, Integer gender, String name) {
        this.id = id;
        this.readerNo = readerNo;
        this.createTime = createTime;
        this.status = status;
        this.registerDate = registerDate;
        this.address = address;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReaderNo() {
        return readerNo;
    }

    public void setReaderNo(String readerNo) {
        this.readerNo = readerNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getGender() {
        return gender;
    }

    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(Date registerDate) {
        this.registerDate = registerDate;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
