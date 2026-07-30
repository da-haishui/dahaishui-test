package edu.hut.zh.dto;

import java.util.Date;

public class OverdueBookDTO {

    private String recordNo;            // 借阅编号(borrow_record)
    private String readerName;          // 读者姓名(reader)
    private String readerNo;            // 读者证号(reader)
    private String phone;               // 读者手机号(reader)
    private String bookName;            // 书名(book)
    private Date borrowDate;            // 借书日期(borrow_record)
    private Date dueDate;               // 应还日期(borrow_record)
    private Integer overdueDays;        // 逾期天数(SQL 计算得出)

    public OverdueBookDTO() {
    }

    public String getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(String recordNo) {
        this.recordNo = recordNo;
    }

    public String getReaderName() {
        return readerName;
    }

    public void setReaderName(String readerName) {
        this.readerName = readerName;
    }

    public String getReaderNo() {
        return readerNo;
    }

    public void setReaderNo(String readerNo) {
        this.readerNo = readerNo;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Integer getOverdueDays() {
        return overdueDays;
    }

    public void setOverdueDays(Integer overdueDays) {
        this.overdueDays = overdueDays;
    }

    @Override
    public String toString() {
        return "OverdueBookDTO{" +
                "recordNo='" + recordNo + '\'' +
                ", readerName='" + readerName + '\'' +
                ", readerNo='" + readerNo + '\'' +
                ", phone='" + phone + '\'' +
                ", bookName='" + bookName + '\'' +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", overdueDays=" + overdueDays +
                '}';
    }
}
