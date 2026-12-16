package Sec12_Ex1.ra;

import Sec12_Ex1.ra.business.ProcductBusiness;
import Sec12_Ex1.ra.entity.Product;

import java.util.Scanner;

public class main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProcductBusiness pb = new ProcductBusiness();
        Boolean run= true;
        int choice = -1;
        do {
            System.out.println("\n********** QUAN LY SAN PHAM **********");
            System.out.println("1. Them san pham");
            System.out.println("2. Danh sach san pham");
            System.out.println("3. Cap nhat san pham theo ma san pham");
            System.out.println("4. Xoa san pham theo ma san pham");
            System.out.println("5. Tim kiem san pham theo ten");
            System.out.println("6. Sap xep san pham theo gia tang dan");
            System.out.println("7. Sap xep san pham theo so luong giam dan");
            System.out.println("8. Thoat");
            System.out.println("*************************************");
             try {
                 System.out.print("Lua chon cua ban: ");
                 choice = Integer.parseInt(sc.nextLine());

                 switch (choice) {
                     case 1:
                         pb.addProduct(sc);
                         break;

                     case 2:
                         pb.displayProductList();
                         break;

                     case 3:
                         pb.updateProduct(sc);
                         break;

                     case 4:
                         pb.deleteProduct(sc);
                         break;

                     case 5:
                         pb.searchProduct(sc);
                         break;

                     case 6:
                         pb.sortByPrice();
                         break;

                     case 7:
                         pb.sortByQuantity();
                         break;

                     case 8:
                         System.out.println("Cam on ban da su dung chuong trinh!");
                         run= false;
                         break;

                     default:
                         System.out.println("Lua chon khong hop le! Vui long chon lai.");
                 }

             } catch (NumberFormatException e) {
                 System.out.println("Vui long nhap so nguyen tu 1 den 8.");
             }
        } while (run == true);
    }
}
