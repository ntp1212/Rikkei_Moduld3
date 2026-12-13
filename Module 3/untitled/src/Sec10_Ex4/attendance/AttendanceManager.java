package Sec10_Ex4.attendance;

import java.util.ArrayList;

public class AttendanceManager implements Manage<Student>{
    private ArrayList<Student> StudentsList = new ArrayList<>();

    @Override
    public void add(Student item) {
        StudentsList.add(item);
        System.out.println("Them sinh vien thanh cong!");
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < StudentsList.size()) {
            StudentsList.set(index, item);
            System.out.println("Cap nhat sinh vien thanh cong!");
        } else {
            System.out.println("Vi tri sinh vien khong hop le!");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < StudentsList.size()) {
            StudentsList.remove(index);
            System.out.println("Xoa sinh vien thanh cong!");
        } else {
            System.out.println("Vi tri sinh vien khong hop le!");
        }
    }

    @Override
    public void display() {
        if (StudentsList.isEmpty()) {
            System.out.println("Danh sach sinh vien trong!");
            return;
        }

        System.out.println("\n===== DANH SACH SINH VIEN =====");

        for (int i = 0; i < StudentsList.size(); i++) {
            System.out.println("Vi tri: " + (i + 1));
            StudentsList.get(i).displayData();
            System.out.println("----------------------");
        }
    }


}
