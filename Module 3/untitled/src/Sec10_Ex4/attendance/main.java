package Sec10_Ex4.attendance;

import java.util.Scanner;

public class main {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();

        int choice;

        do {
            System.out.println("\n===== QUAN LY DIEM DANH =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Sua sinh vien");
            System.out.println("3. Xoa sinh vien");
            System.out.println("4. Hien thi danh sach");
            System.out.println("5. Thoat");
            System.out.print("Nhap lua chon: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Nhap ten sinh vien: ");
                        String addName = sc.nextLine().trim();

                        if (addName.isEmpty()) {
                            System.out.println("Ten sinh vien khong duoc de trong!");
                            break;
                        }

                        manager.add(new Student(addName));
                        break;

                    case 2:
                        manager.display();

                        System.out.print("Nhap vi tri sinh vien can sua: ");
                        int updateIndex = Integer.parseInt(sc.nextLine()) - 1;

                        System.out.print("Nhap ten moi: ");
                        String updateName = sc.nextLine().trim();

                        if (updateName.isEmpty()) {
                            System.out.println("Ten sinh vien khong duoc de trong!");
                            break;
                        }

                        manager.update(updateIndex, new Student(updateName));
                        break;

                    case 3:
                        manager.display();

                        System.out.print("Nhap vi tri sinh vien can xoa: ");
                        int deleteIndex = Integer.parseInt(sc.nextLine()) - 1;

                        manager.delete(deleteIndex);
                        break;

                    case 4:
                        manager.display();
                        break;

                    case 5:
                        System.out.println("Thoat chuong trinh!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
                choice = 0;
            }

        } while (choice != 5);
    }
}
