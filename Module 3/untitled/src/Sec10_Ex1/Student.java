package Sec10_Ex1;

import java.util.Scanner;

public class Student {
    String name;
    int age;
    Double gpa;

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(this.name.trim() == "") {
            System.out.println("Khong duoc de trong ten sv.");
        } else {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age<0) {
            System.out.println("Tuoi khong the nho hon 0!!!");
        } else {
            this.age = age;
        }
    }

    public Double getGpa() {
        return gpa;
    }

    public void setGpa(Double gpa) {
        if (gpa<0 || gpa>10) {
            System.out.println("GPA khong the nam ngoai khoang 0-10");
        } else {
            this.gpa = gpa;
        }
    }

    public Student(String name, int age, Double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
    public void displayInfo() {
        System.out.println("Ten sv: "+name);
        System.out.println("Tuoi sv: "+age);
        System.out.println("Dien tb: "+gpa);
    }
    public void inputData (Scanner sc) {
        System.out.print("Nhap ten sinh vien: ");
        name=sc.nextLine();
        if(name.trim()=="") {
            name= sc.nextLine();
        }
        System.out.print("Nhap tuoi sinh vien: ");
        age=Integer.parseInt(sc.nextLine());
        System.out.print("Nhap dien tb sinh vien: ");
        gpa=Double.parseDouble(sc.nextLine());
    }

}
