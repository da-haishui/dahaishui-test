package edu.hut.zh.task1;


import java.util.ArrayList;
import java.util.List;

/**
 * 要求：
 * 1. 商品类：商品ID、名称、价格、库存
 * 2. 购物车项：商品、数量
 * 3. 购物车：能够添加商品、删除商品、修改数量、清空购物车、计算总价
 * 4. 添加商品时要检查库存
 */


public class ShoppingCart {
    private List<CartItem> items = new ArrayList<>();

    public boolean addProduct(Product product, int quantity) {
        // 实现添加商品，检查库存
        if (product.getStock() >= quantity) {
            items.add(new CartItem(quantity, product));
            return true;
        }
        return false;
    }

    public boolean removeProduct(String productId) {
        // 实现删除商品
//        遍历每个订单,获取对应的商品,查看对应的Id,相等则移除
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(productId)) {
                items.remove(item);
                return true;
            }
        }

        return false;
    }

    public boolean updateQuantity(String productId, int newQuantity) {
        // 实现修改数量
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(productId)) {
                if (newQuantity <= item.getProduct().getStock()) {
                    item.setQuantity(newQuantity);
                    return true;
                }
            }
        }
        return false;
    }

    public double calculateTotal() {

        // 计算总价
        double total = 0;
        for (CartItem item : items) {
            total += item.getProduct().getPrice() * item.getQuantity();

        }
        return total;
    }

    public void clear() {
        // 清空购物车
        items.clear();
    }

    public void displayCart() {
        // 显示购物车内容
        int count = 1;
        for (CartItem item : items) {
            System.out.println("订单" + count++ + ":" + item.getProduct().getName() + " :" + item.getQuantity());
        }
    }


}
