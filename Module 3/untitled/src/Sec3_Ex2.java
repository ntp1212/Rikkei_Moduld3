import java.util.Scanner;

public class Sec3_Ex2 {
    static void main() {
            Scanner sc = new Scanner(System.in);

            int luaChon;

            // Cac bien luu thong ke
            int soHocVien = 0;
            double tongDiem = 0;
            double diemCaoNhat = 0;
            double diemThapNhat = 10;

            do {
                // Hien thi menu
                System.out.println("\n********** MENU NHAP DIEM **********");
                System.out.println("1. Nhap diem hoc vien");
                System.out.println("2. Hien thi thong ke");
                System.out.println("3. Thoat");
                System.out.print("Lua chon cua ban: ");

                luaChon = sc.nextInt();

                switch (luaChon) {
                    case 1:
                        double diem;

                        while (true) {
                            System.out.print("Nhap diem hoc vien (-1 de ket thuc): ");
                            diem = sc.nextDouble();

                            // Ket thuc nhap diem
                            if (diem == -1) {
                                break;
                            }

                            // Kiem tra diem hop le
                            if (diem < 0 || diem > 10) {
                                System.out.println("Diem khong hop le! Vui long nhap lai.");
                                continue;
                            }

                            // Cap nhat thong ke
                            soHocVien++;
                            tongDiem += diem;

                            if (diem > diemCaoNhat) {
                                diemCaoNhat = diem;
                            }

                            if (diem < diemThapNhat) {
                                diemThapNhat = diem;
                            }

                            // Xep loai hoc luc
                            if (diem < 5) {
                                System.out.println("Xep loai: Yeu");
                            } else if (diem < 7) {
                                System.out.println("Xep loai: Trung Binh");
                            } else if (diem < 8) {
                                System.out.println("Xep loai: Kha");
                            } else if (diem < 9) {
                                System.out.println("Xep loai: Gioi");
                            } else {
                                System.out.println("Xep loai: Xuat sac");
                            }
                        }

                        System.out.println("Da ket thuc nhap diem.");
                        break;

                    case 2:
                        if (soHocVien == 0) {
                            System.out.println("Chua co du lieu.");
                        } else {
                            double diemTrungBinh = tongDiem / soHocVien;

                            System.out.println("\n====== THONG KE DIEM ======");
                            System.out.println("So hoc vien: " + soHocVien);
                            System.out.printf("Diem trung binh: %.2f%n", diemTrungBinh);
                            System.out.println("Diem cao nhat: " + diemCaoNhat);
                            System.out.println("Diem thap nhat: " + diemThapNhat);
                        }
                        break;

                    case 3:
                        System.out.println("Cam on ban da su dung chuong trinh!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Lua chon khong hop le! Vui long chon lai.");
                }

            } while (true);

        }
}
