package edu.hut.zh.dto;

import java.math.BigDecimal;

public class BookDetailDTO {
    // ===== 来自 book 表的字段 =====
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

    // ===== 联表 book_category 得到的额外字段 =====
    private String categoryName;        // 分类名称

    public BookDetailDTO() {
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

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
