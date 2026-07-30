package edu.hut.zh.task1;

public class Test {
    public static void main(String[] args) {
        // 新建几个 Product 对象用于测试
        Product p1 = new Product("P001", "iPhone 15", 5999.0, 10);
        Product p2 = new Product("P002", "MacBook Pro", 12999.0, 5);
        Product p3 = new Product("P003", "AirPods Pro", 1899.0, 20);
        Product p4 = new Product("P004", "iPad Air", 4599.0, 8);

        // 打印查看
        System.out.println(p1.getId() + " " + p1.getName() + " " + p1.getPrice() + " 库存:" + p1.getStock());
        System.out.println(p2.getId() + " " + p2.getName() + " " + p2.getPrice() + " 库存:" + p2.getStock());
        System.out.println(p3.getId() + " " + p3.getName() + " " + p3.getPrice() + " 库存:" + p3.getStock());
        System.out.println(p4.getId() + " " + p4.getName() + " " + p4.getPrice() + " 库存:" + p4.getStock());
        ShoppingCart sc = new ShoppingCart();
        System.out.println("添加商品是否成功:" + sc.addProduct(p1, 3));
        sc.addProduct(p2, 3);
        sc.addProduct(p3, 3);
//        展示购物车内容
        sc.displayCart();
        sc.removeProduct("P001");
        //        展示购物车内容
        sc.displayCart();
        sc.updateQuantity("P002", 5);
        //        展示购物车内容
        sc.displayCart();
        System.out.println("商品总价为:" + sc.calculateTotal());
        sc.displayCart();
        sc.clear();
        //        展示购物车内容
        sc.displayCart();


    }
}
