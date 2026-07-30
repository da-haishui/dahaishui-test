package edu.hut.zh.dto;

import edu.hut.zh.entity.BorrowRecord;

import java.util.Date;
import java.util.List;

public class ReaderBorrowDTO {
    // ===== 来自 reader 表的字段 =====
    private Integer id;                 // 读者ID
    private String readerNo;            // 读者证号
    private String name;                // 姓名
    private Integer gender;             // 性别
    private String phone;               // 手机号
    private String email;               // 邮箱
    private Integer status;             // 状态: 0-冻结, 1-正常
    private Date registerDate;          // 注册日期

    // ===== 关联的借阅记录 =====
    private List<BorrowRecord> borrowRecords;   // 该读者的所有借阅记录

    public ReaderBorrowDTO() {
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

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(Date registerDate) {
        this.registerDate = registerDate;
    }

    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    public void setBorrowRecords(List<BorrowRecord> borrowRecords) {
        this.borrowRecords = borrowRecords;
    }

    @Override
    public String toString() {
        return "ReaderBorrowDTO{" +
                "id=" + id +
                ", readerNo='" + readerNo + '\'' +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", status=" + status +
                ", registerDate=" + registerDate +
                ", borrowRecords=" + borrowRecords +
                '}';
    }
}
