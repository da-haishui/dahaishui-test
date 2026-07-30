package edu.hut.zh.entity;

import java.util.Date;

public class BookCategory {

    private Integer id;                 // 分类ID
    private String categoryName;        // 分类名称
    private String description;         // 分类描述
    private Integer sortOrder;          // 排序号
    private Date createTime;            // 创建时间

    public BookCategory() {
    }

    public BookCategory(Integer id, String categoryName, String description, Integer sortOrder, Date createTime) {
        this.id = id;
        this.categoryName = categoryName;
        this.description = description;
        this.sortOrder = sortOrder;
        this.createTime = createTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "BookCategory{" +
                "id=" + id +
                ", categoryName='" + categoryName + '\'' +
                ", description='" + description + '\'' +
                ", sortOrder=" + sortOrder +
                ", createTime=" + createTime +
                '}';
    }
}
