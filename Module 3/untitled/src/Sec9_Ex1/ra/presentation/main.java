package Sec9_Ex1.ra.presentation;

import Sec9_Ex1.ra.entity.Student;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class main {
    static ArrayList<Student> StudentsList = new ArrayList<>();
    static void main() {
        boolean run = true;

        Scanner sc= new Scanner(System.in);
        int choice=-1;
        do {
            System.out.println("\n************** QUAN LY SINH VIEN **************");
            System.out.println("1. Hien thi danh sach sinh vien");
            System.out.println("2. Them sinh vien");
            System.out.println("3. Cap nhat thong tin sinh vien theo ma sinh vien");
            System.out.println("4. Xoa sinh vien theo ma sinh vien");
            System.out.println("5. Tim sinh vien theo ten sinh vien");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Chao mung den voi chuc nang hien thi danh sach sinh vien");
                        displayStudents();
                        break;
                    case 2:
                        System.out.println("Chao mung den voi chuc nang them danh sach sinh vien");
                        addStudent(sc);
                        break;
                    case 3:
                        System.out.println("Chao mung den voi chuc nang cap nhat thong tin sinh vien theo ma sinh vien");
                        updateStudent(sc);
                        break;
                    case 4:
                        System.out.println("Chao mung den voi chuc nang xoa sinh vien theo ma sinh vien");
                        deleteStudent(sc);
                        break;
                    case 5:
                        System.out.println("Chao mung den voi chuc nang tim sinh vien theo ten sinh vien");
                        searchStudent(sc);
                        break;
                    case 6:
                        System.out.println("Ban da thoat chuong trinh");
                        run = false;
                        break;
                    default:
                        System.out.println("Vui long nhap so tu 1 den 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 1 den 6.");
            }
        } while (run==true);

    }

    public static void displayStudents() {
        if (StudentsList.isEmpty()){
            System.out.println("Danh sach hien dang trong!!!");
        } else {
            System.out.println("***************Danh sach sinh vien**************************");
            for(Student st:StudentsList) {
                st.displayData();
            }
        }
    }
    public static void addStudent(Scanner sc) {
        String flag;
        do {
            Student st = new Student();
            System.out.println("Nhap thong tin sinh vien: ");
            st.inputData(sc);
            System.out.println("Ban co muon tiep tuc them sinh vien???(Y/N)");
            StudentsList.add(st);
            flag =sc.nextLine();

        }while (flag.equalsIgnoreCase("Y"));

    }
    public static void updateStudent(Scanner sc) {
        System.out.print("Vui long nhap ma sinh vien muon cap nhat thong tin: ");
        String updateId = sc.nextLine();
        boolean found = false;
        for(Student st: StudentsList) {
            if(st.getStudentId().equalsIgnoreCase(updateId)) {
                System.out.println("Da tim thay thong tin sinh vien: ");
                st.displayData();
                System.out.print("Nhap ten moi cua sinh vien: ");
                st.setName(sc.nextLine());
                System.out.print("Nhap tuoi moi cua sinh vien: ");
                st.setAge(Integer.parseInt(sc.nextLine()));
                System.out.println("Nhap chuyen nhanh moi cua sinh vien");
                st.setMajor((sc.nextLine()));
                System.out.println(" Da cap nhat thanh cong");
                found = true;
                break;
            }
        }
        if(found = false) {
            System.out.println("Khong tin thay sinh vien "+updateId);
        }
    }
    public static void deleteStudent(Scanner sc) {
        System.out.print("Vui long nhap ma sinh vien muon xoa: ");
        String deleteId = sc.nextLine();
        boolean deleteFound = false;
        for(int i=0; i<StudentsList.size();i++) {
            if(StudentsList.get(i).getStudentId().equalsIgnoreCase(deleteId)) {
                StudentsList.remove(i);
                System.out.println("Da xoa thanh cong sinh vien co ma sinh vien "+deleteId);
                deleteFound = true;
                break;
            } else {
                deleteFound=false;
            }

        }
        if(deleteFound==false) {
            System.out.println("Khong tin thay sinh vien co ma sv: "+deleteId);
        }
    }
    public static void searchStudent(Scanner sc) {
        System.out.print("Vui long nhap ten sinh vien muon tim kiem: ");
        String searchSt = sc.nextLine().trim();
        int count = 0;
        boolean searchFound = false;
        for(Student st : StudentsList) {

            if(st.getName().toLowerCase().contains(searchSt.toLowerCase())) {
               st.displayData();
               count++;
               searchFound =true;
            }

        }
        if (searchFound==false) {
            System.out.println("Khong tim thay.");
        }
    }





}
