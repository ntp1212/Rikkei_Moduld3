package Sec12_Ex1.ra.entity;

import java.util.Scanner;

public class Product {
    private int productId;
    private String productName;
    private Float price;
    private String category;
    private int quantity;
    private static int nextId = 1;

    public Product() {
        this.productId = nextId++;
    }

    public Product(String productName, Float price, String category, int quantity) {
        this.productId = nextId++;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }



    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void inputData(Scanner sc) {
        while (true) {
            System.out.println("Nhap ten san pham: ");
            String name = sc.nextLine().trim();
            if (name.length() >= 10 && name.length() <= 50) {
                this.productName = name;
                break;
            }
            System.out.println("Ten san pham phai tu 10-50 ki tu!!!");
        }
        while (true) {
            try {
                System.out.println("Nhap gia san pham: ");
                Float price = Float.parseFloat(sc.nextLine());
                if (price >= 0) {
                    this.price = price;
                    break;
                }
                System.out.println("Gia khong duoc phep nho hon 0!!!");
            } catch (NumberFormatException e) {
                System.out.println("Gia phai la mot so!!!");
            }
        }
        while (true) {
            System.out.println("Nhap loai san pham: ");
            String category = sc.nextLine().trim();
            if (category.length() > 0 && category.length() <= 200) {
                this.category = category;
                break;
            }
            System.out.println("Category phai tu 0-200 ki tu!!!");
        }
        while (true) {
            try {
                System.out.println("Nhap so luong ton kho: ");
                int quantity = Integer.parseInt(sc.nextLine());
                if (quantity >= 0) {
                    this.quantity = quantity;
                    break;
                }
                System.out.println("So luong san pham khong the nho hon 0!!!");
            } catch (NumberFormatException e) {
                System.out.println("So luong phai la 1 so nguyen duong!!!");
            }
        }

    }

    @Override

    public String toString () {
        return "Product ID: " + productId
                + " | Ten: " + productName
                + " | Gia: " + price
                + " | Danh muc: " + category
                + " | So luong: " + quantity;
    }

}
