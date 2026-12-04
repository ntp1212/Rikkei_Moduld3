package Sec7_Ex3;

import java.util.Scanner;

public class main {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        Person p1= new Person();
        Person p2 = new Person();
        System.out.println("Nhap ten nguoi thu 1: ");
        p1.setName(sc.nextLine());
        System.out.println("Nhap tuoi nguoi thu 1");
        p1.setAge(Integer.parseInt(sc.nextLine()));
        System.out.println("Nhap ten nguoi thu 2: ");
        p2.setName(sc.nextLine());
        System.out.println("Nhap tuoi nguoi thu 2");
        p2.setAge(Integer.parseInt(sc.nextLine()));
        if(p1.getAge()>p2.getAge()){
            System.out.println("Nguoi thu nhat lon hon nguoi thu hai.");
        } else {
            System.out.println("Nguoi thu hai lon hon nguoi thu nhat.");

        }
    }
}
