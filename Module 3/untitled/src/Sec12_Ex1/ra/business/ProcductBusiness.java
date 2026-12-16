package Sec12_Ex1.ra.business;

import Sec12_Ex1.ra.entity.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class ProcductBusiness {
    ArrayList<Product> productList = new ArrayList<>();
    Scanner sc= new Scanner(System.in);
    private Boolean isDuplicate(String name, int excludeId) {
        for (Product p:productList) {
            if(p.getProductName().equalsIgnoreCase(name) && p.getProductId() != excludeId) {
                return true;
            }

            }
        return false;
    }
    private String inputUniqueName (Scanner sc, int excludeId) {
        while (true) {
            System.out.println("Nhap ten san pham: ");
            String name = sc.nextLine().trim();
            if(name.length()<10 || name.length()>=50) {
                System.out.println("Ten phai tu 10-50 ki tu!!!");
                continue;
            }
            if(isDuplicate(name,excludeId)) {
                System.out.println("Ten da ton tai, vui long nhap ten khac!!!");
                continue;
            }
            return name;
        }

    }

    public void  addProduct(Scanner sc) {
        Product p = new Product();
        p.inputData(sc);
        while (isDuplicate(p.getProductName(),-1)) {
            System.out.println("Ten san pham da ton tai!!!");
            p.setProductName(inputUniqueName(sc, -1));
        }
        productList.add(p);
        System.out.println("Them san pham thanh cong!");
        System.out.println(p);
    }
    public void  displayProductList () {
            if(productList.isEmpty()) {
                System.out.println("Danh sach san pham dang trong!!!");
            } else {
                System.out.println("-----------Danh sach san pham-------------");
                for(Product p: productList) {
                    System.out.println(p);
                }
            }

    }
    public Product findProduct (int id) {
        for(Product p: productList) {
            if(p.getProductId() == id) {
                return p;
            }
        }
        return null;
    }
    private float inputPrice(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Nhap gia moi: ");
                float price = Float.parseFloat(scanner.nextLine());

                if (Float.isFinite(price) && price > 0) {
                    return price;
                }

                System.out.println("Gia phai lon hon 0!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so thuc!");
            }
        }
    }
    private int inputQuantity(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Nhap so luong moi: ");
                int quantity = Integer.parseInt(scanner.nextLine());

                if (quantity >= 0) {
                    return quantity;
                }

                System.out.println("So luong phai >= 0!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    public void updateProduct (Scanner sc) {
        try {
            System.out.print("Nhap ma san pham can cap nhat: ");
            int updateId = Integer.parseInt(sc.nextLine());
            Product p = findProduct(updateId);
            if (p==null) {
                System.out.println("Khong tim thay san pham can cap nhat!!!");
                return;
            }
            System.out.println("Thong tin san pham hien tai:");
            System.out.println(p);
            p.setProductName(inputUniqueName(sc, updateId));
            p.setPrice(inputPrice(sc));
            while (true) {
                System.out.print("Nhap loai san pham moi: ");
                String category = sc.nextLine().trim();

                if (category.length() <= 200) {
                    p.setCategory(category);
                    break;
                }

                System.out.println("Danh muc toi da 200 ky tu!");
            }
            p.setQuantity(inputQuantity(sc));
            System.out.println("Cap nhat san pham thanh cong!");

        } catch (NumberFormatException e) {
            System.out.println("Loi. Id phai la 1 so nguyen!!!");
        }
    }
    public void deleteProduct(Scanner sc) {
        try {
            System.out.print("Nhap ma san pham can xoa: ");
            int id = Integer.parseInt(sc.nextLine());

            Product product = findProduct(id);

            if (product == null) {
                System.out.println("Khong tim thay san pham!");
                return;
            }
            productList.remove(product);

            System.out.println("Xoa san pham thanh cong!");

        } catch (NumberFormatException e) {
            System.out.println("Ma san pham phai la so nguyen!");
        }
    }
    public void searchProduct(Scanner sc) {
        System.out.print("Nhap tu khoa tim kiem: ");
        String keyword = sc.nextLine().trim();

        int count = 0;

        for (Product p : productList) {
            if (p.getProductName().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println(p);
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Khong tim thay san pham!");
        }
    }
    public void sortByPrice() {
        productList.sort(Comparator.comparingDouble(Product::getPrice));
        System.out.println("Da sap xep theo gia tang dan.");
        displayProductList();
    }
    public void sortByQuantity() {
        productList.sort(Comparator.comparingInt(Product::getQuantity).reversed());
        System.out.println("Da sap xep theo so luong giam dan.");
        displayProductList();
    }



}



