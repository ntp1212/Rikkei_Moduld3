package Sec11_Ex4.Product;

import java.util.HashMap;

public class ProductManager {
    private HashMap<Integer,Product> productsList = new HashMap<>();
    // Them san pham
    public void add(Product item) {

        if (productsList.containsKey(item.getId())) {
            System.out.println("ID san pham da ton tai!");
            return;
        }

        productsList.put(item.getId(), item);
        System.out.println("Them san pham thanh cong!");
    }

    // Sua san pham
    public void update(int id, Product item) {

        if (productsList.containsKey(id)) {
            productsList.put(id, item);
            System.out.println("Cap nhat san pham thanh cong!");
        } else {
            System.out.println("Khong tim thay san pham!");
        }
    }

    // Xoa san pham
    public void delete(int id) {

        if (productsList.containsKey(id)) {
            productsList.remove(id);
            System.out.println("Xoa san pham thanh cong!");
        } else {
            System.out.println("Khong tim thay san pham!");
        }
    }

    // Hien thi danh sach
    public void display() {

        if (productsList.isEmpty()) {
            System.out.println("Danh sach san pham trong!");
            return;
        }

        System.out.println("\n===== DANH SACH SAN PHAM =====");
        System.out.printf("%-10s %-20s %-15s%n",
                "ID", "NAME", "PRICE");

        for (Product p : productsList.values()) {
            p.displayData();
        }
    }

    // Loc san pham co gia > 100
    public void filterProduct() {

        boolean found = false;

        System.out.println("\n===== SAN PHAM CO GIA LON HON 100 =====");

        for (Product p : productsList.values()) {

            if (p.getPrice() > 100) {
                p.displayData();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong co san pham phu hop!");
        }
    }

    // Tinh tong gia tri san pham
    public void calculateTotalPrice() {

        double total = 0;

        for (Product p : productsList.values()) {
            total += p.getPrice();
        }

        System.out.println("Tong gia tri san pham: " + total);
    }


}
