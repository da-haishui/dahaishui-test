package edu.hut.zh.entity;

import java.math.BigDecimal;
import java.util.Date;

public class Book {

    private Integer id;                 // 图书ID
    private String bookName;            // 书名
    private String author;              // 作者
    private String isbn;                // ISBN编号
    private String publisher;           // 出版社
    private Integer publishYear;        // 出版年份
    private Integer categoryId;         // 分类ID
    private Integer totalCount;         // 总数量
    private Integer availableCount;     // 可借数量
    private BigDecimal price;           // 单价
    private Integer status;             // 状态: 0-下架, 1-上架
    private Date createTime;            // 创建时间
    private Date updateTime;            // 更新时间

    public Book() {
    }

    public Book(Integer id, String bookName, String author, String isbn, String publisher, Integer publishYear, Integer categoryId, Integer totalCount, Integer availableCount, BigDecimal price, Integer status, Date createTime, Date updateTime) {
        this.id = id;
        this.bookName = bookName;
        this.author = author;
        this.isbn = isbn;
        this.publisher = publisher;
        this.publishYear = publishYear;
        this.categoryId = categoryId;
        this.totalCount = totalCount;
        this.availableCount = availableCount;
        this.price = price;
        this.status = status;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Integer getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(Integer publishYear) {
        this.publishYear = publishYear;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getAvailableCount() {
        return availableCount;
    }

    public void setAvailableCount(Integer availableCount) {
        this.availableCount = availableCount;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", bookName='" + bookName + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publisher='" + publisher + '\'' +
                ", publishYear=" + publishYear +
                ", categoryId=" + categoryId +
                ", totalCount=" + totalCount +
                ", availableCount=" + availableCount +
                ", price=" + price +
                ", status=" + status +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}
