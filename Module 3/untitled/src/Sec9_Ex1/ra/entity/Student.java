package Sec9_Ex1.ra.entity;

import java.util.Scanner;

public class Student {
    private String studentId;
    private String name;
    private int age;
    private String major;

    public Student() {
    }

    public Student(String studentId, String name, int age, String major) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.major = major;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public int setAge(int age) {
        if(age<0) {
            System.out.println("Tuoi phai lon hon 0");
        } else {
            this.age=age;
        }
        return age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    public void inputData(Scanner sc) {
        System.out.print("Nhap ma sinh vien: ");
        studentId=sc.nextLine();
        System.out.print("Nhap ten sinh vien: ");
        name=sc.nextLine();
        System.out.print("Nhap tuoi sinh vien: ");
        age=Integer.parseInt(sc.nextLine());
        System.out.print("Nhap chuyen nganh sinh vien: ");
        major=sc.nextLine();
    }
    public void displayData(){
        System.out.printf("Ma sinh vien: %-20s\nName: %-20s\nAge: %-10d\nMajor: %-20s\n",studentId,name,age,major);

    }
}
