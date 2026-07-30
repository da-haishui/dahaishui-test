package edu.hut.zh.annotation;

public class Product {
    @Range(min = 1, max = 50, msg = "价格错误")
    private Double price;
    private Integer quantity;

    public Product() {
    }

    public Product(Double price, Integer quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
