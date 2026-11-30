import java.util.Scanner;

public class Sec5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        // Ex1
        System.out.println("Ex1");
        System.out.print("Nhap chuoi van ban: ");
        String chuoi = sc.nextLine();
        System.out.print("Nhap tu can tim: ");
        String tuCanTim = sc.nextLine();
        int viTri = chuoi.indexOf(tuCanTim);
        if (viTri != -1) {
            System.out.println("Tim thay tu '" + tuCanTim + "'");
            System.out.println("Vi tri dau tien: " + viTri);
        } else {
            System.out.println("Khong tim thay tu '" + tuCanTim + "' trong chuoi.");
        }
        // Ex2
        System.out.println("Ex2");
        StringBuilder sb = new StringBuilder("Hello, Java World!");
        System.out.println("Chuoi ban dau: " + sb);
        sb.delete(5, 10);
        System.out.println("Sau khi xoa: " + sb);
        int start = sb.indexOf("World");
        if (start != -1) {
            sb.replace(start, start + 5, "Universe");
        }
        System.out.println("Sau khi thay the: " + sb);
        //Ex3
        System.out.println("Ex3");
        System.out.println("Nhap chuoi ban dau");

        String chuoi3 = sc.nextLine();
        String ketQua = chuoi3.replaceAll("[0-9]", "*");
        System.out.println("Chuoi sau khi thay the: " + ketQua);
        //Ex4
        System.out.println("Ex4");
        System.out.print("Nhap dia chi email: ");
        String email = sc.nextLine();
        email = email.trim();
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";
        if (email.matches(regex)) {
            System.out.println("Email hop le");
        } else {
            System.out.println("Email khong hop le");
        }


    }
}
