package Sec13_Ex2;


import Sec13_Ex2.business.dao.IStudentDao;
import Sec13_Ex2.business.dao.IStudentDaoIPML;
import Sec13_Ex2.ultils.ConectionDB;

import java.util.Scanner;

public class Aplication {

    static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
        IStudentDao studentDao = new IStudentDaoIPML();
        int choice;
        do {
            System.out.println("\n========== STUDENT MANAGEMENT ==========");
            System.out.println("1. Hien thi danh sach sinh vien");
            System.out.println("2. Them moi sinh vien");
            System.out.println("3. Sua sinh vien");
            System.out.println("4. Xoa sinh vien");
            System.out.println("5. Tim kiem sinh vien");
            System.out.println("6. Thoat");
            System.out.println("========================================");

            choice = inputChoice(sc);
            switch (choice) {

                case 1:
                    studentDao.getAllStudent();
                    break;

                case 2:
                    studentDao.addStudent();
                    break;

                case 3:
                case 4:
                case 5:
                    System.out.println("Chuc nang chua duoc trien khai!");
                    break;

                case 6:
                    System.out.println("Thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 6);

        sc.close();
        }
    }
    public static int inputChoice(Scanner sc) {

        while (true) {

            try {
                System.out.print("Nhap lua chon: ");

                int choice = Integer.parseInt(sc.nextLine().trim());

                if (choice < 1 || choice > 6) {
                    System.out.println("Vui long nhap tu 1 den 6!");
                    continue;
                }

                return choice;

            } catch (NumberFormatException e) {

                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }
}
