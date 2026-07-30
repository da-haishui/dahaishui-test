package edu.hut.zh.entity;

import java.math.BigDecimal;
import java.util.Date;

public class BorrowRecord {

    private Integer id;                 // 记录ID
    private String recordNo;            // 借阅编号
    private Integer readerId;           // 读者ID
    private Integer bookId;             // 图书ID
    private Date borrowDate;            // 借书日期
    private Date dueDate;               // 应还日期
    private Date returnDate;            // 实际还书日期
    private Integer status;             // 状态: 1-借出, 2-已归还, 3-逾期未还, 4-丢失
    private BigDecimal fine;            // 罚款金额
    private String remark;              // 备注
    private Date createTime;            // 创建时间
    private Date updateTime;            // 更新时间

    // 扩展字段（用于关联查询）
    private Reader reader;              // 读者对象
    private Book book;                  // 图书对象        // 创建时间

    public BorrowRecord() {
    }

    public BorrowRecord(Integer id, String recordNo, Integer readerId, Integer bookId, Date borrowDate, Date dueDate, Date returnDate, Integer status, BigDecimal fine, String remark, Date createTime, Date updateTime, Reader reader, Book book) {
        this.id = id;
        this.recordNo = recordNo;
        this.readerId = readerId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
        this.fine = fine;
        this.remark = remark;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.reader = reader;
        this.book = book;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(String recordNo) {
        this.recordNo = recordNo;
    }

    public Integer getReaderId() {
        return readerId;
    }

    public void setReaderId(Integer readerId) {
        this.readerId = readerId;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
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

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public BigDecimal getFine() {
        return fine;
    }

    public void setFine(BigDecimal fine) {
        this.fine = fine;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    @Override
    public String toString() {
        return "BorrowRecord{" +
                "id=" + id +
                ", recordNo='" + recordNo + '\'' +
                ", readerId=" + readerId +
                ", bookId=" + bookId +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", status=" + status +
                ", fine=" + fine +
                ", remark='" + remark + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", reader=" + reader +
                ", book=" + book +
                '}';
    }
}
