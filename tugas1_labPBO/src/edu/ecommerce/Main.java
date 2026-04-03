package edu.ecommerce;

public class Main {
    public static void main(String[] args) {
        Order pesanan = new Order("ORD-001", "Fikri");

        Order.OrderItem[] daftarItem = {
                pesanan.new OrderItem("Laptop Lenovo", 12000000, 1),
                pesanan.new OrderItem("Mouse Wireless", 150000, 2),
                pesanan.new OrderItem("Keyboard Mechanical", 400000, 1)
        };

        pesanan.hitungTotal(daftarItem);
        pesanan.tampilkanRincian(daftarItem);
    }
}