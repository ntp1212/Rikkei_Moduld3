package Sec10_Ex1;

import java.util.ArrayList;
import java.util.Scanner;

public class main {

    static ArrayList<Student> StudentList = new ArrayList<>();
    static void main() {
        Scanner sc = new Scanner(System.in);
        boolean run= true;
        int choice = -1;
        do {
            System.out.printf("\n**************Chao mung den voi he thong quan li sinh vien!!!*********");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("0. Thoat");
            System.out.print("Lua chon cua ban: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 :
                        addStudent(sc);
                        break;
                    case 2:
                        displayStudents(sc);
                        break;
                    case 3:
                        run = false;
                        System.out.println("Cam on ban da su dung chuong trinh!!!");
                        break;
                    default:
                        System.out.println("Co loi xay ra. Vui long nhap so nguyen tu 0 den 2!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Co loi xay ra. Vui long nhap so nguyen!!!");
            }
        } while (run == true);
    }
    public static void addStudent(Scanner sc) {
        String flag;
        do {
            Student st =new Student();
            String nameInput;
            String ageInput;
            String gpaInput;
            try {
                System.out.println("Nhap thong tin sinh vien: ");
                System.out.print("Nhap ten sinh vien: ");
                nameInput= sc.nextLine().trim();
                if(nameInput.isEmpty()) {
                    System.out.println("Ten sinh vien khong duoc de trong!");
                    return;
                }
                System.out.print("Nhap tuoi: ");
                ageInput = sc.nextLine().trim();
                if (ageInput.isEmpty()) {
                    System.out.println("Tuoi khong duoc de trong!");
                    return;
                };
                int age = Integer.parseInt(ageInput);
                if (age <= 0) {
                    System.out.println("Tuoi phai lon hon 0!");
                    return;
                }
                System.out.print("Nhap diem trung binh: ");
                gpaInput = sc.nextLine().trim();

                if (gpaInput.isEmpty()) {
                    System.out.println("Diem trung binh khong duoc de trong!");
                    return;
                }
                double gpa = Double.parseDouble(gpaInput);
                if (gpa < 0 || gpa > 10) {
                    System.out.println("Diem phai tu 0 den 10!");
                    return;
                }
                Student student = new Student(nameInput, age, gpa);
                StudentList.add(student);


            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap dung dinh dang so!!!");
            }
            System.out.println("Ban co muon tiep tuc them sinh vien???(Y/N)");
            StudentList.add(st);
            flag =sc.nextLine();
            System.out.println("Them sinh vien thanh cong!");
        } while (flag.equalsIgnoreCase("Y"));
    }
    public static void displayStudents(Scanner sc) {
        if (StudentList.isEmpty()){
            System.out.println("Danh sach hien dang trong!!!");
        } else {
            System.out.println("***************Danh sach sinh vien**************************");
            for(Student st:StudentList) {
                st.displayInfo();
            }
        }
    }



}
