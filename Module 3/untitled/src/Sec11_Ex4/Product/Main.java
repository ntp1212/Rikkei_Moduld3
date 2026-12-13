package Sec11_Ex4.Product;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ProductManager manager = new ProductManager();

        int choice;

        do {
            System.out.println("\n===== QUAN LY SAN PHAM =====");
            System.out.println("1. Them san pham");
            System.out.println("2. Sua san pham");
            System.out.println("3. Xoa san pham");
            System.out.println("4. Hien thi danh sach");
            System.out.println("5. Loc san pham co gia > 100");
            System.out.println("6. Tinh tong gia tri san pham");
            System.out.println("7. Thoat");
            System.out.print("Nhap lua chon: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1: {
                        System.out.print("Nhap ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhap ten san pham: ");
                        String name = sc.nextLine().trim();

                        System.out.print("Nhap gia san pham: ");
                        double price = Double.parseDouble(sc.nextLine());

                        if (name.isEmpty() || price < 0) {
                            System.out.println("Thong tin khong hop le!");
                            break;
                        }

                        Product p = new Product(id, name, price);

                        manager.add(p);
                        break;
                    }

                    case 2: {
                        System.out.print("Nhap ID san pham can sua: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhap ten moi: ");
                        String name = sc.nextLine().trim();

                        System.out.print("Nhap gia moi: ");
                        double price = Double.parseDouble(sc.nextLine());

                        if (name.isEmpty() || price < 0) {
                            System.out.println("Thong tin khong hop le!");
                            break;
                        }

                        Product p = new Product(id, name, price);

                        manager.update(id, p);
                        break;
                    }

                    case 3: {
                        System.out.print("Nhap ID san pham can xoa: ");
                        int id = Integer.parseInt(sc.nextLine());

                        manager.delete(id);
                        break;
                    }

                    case 4:
                        manager.display();
                        break;

                    case 5:
                        manager.filterProduct();
                        break;

                    case 6:
                        manager.calculateTotalPrice();
                        break;

                    case 7:
                        System.out.println("Thoat chuong trinh!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap dung dinh dang so!");
                choice = 0;
            }

        } while (choice != 7);


    }
}
