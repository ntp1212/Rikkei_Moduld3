import java.util.Arrays;
import java.util.Scanner;

public class Sec4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        // Ex4
        System.out.println("Ex4");
        // Nhap kich thuoc mang
        System.out.print("Nhap kich thuoc mang: ");
        int n = sc.nextInt();

        // Kiem tra kich thuoc mang
        if (n <= 0) {
            System.out.println("Kich thuoc rong");
        } else {
            // Khai bao mang
            int[] arr = new int[n];

            // Nhap gia tri tung phan tu
            for (int i = 0; i < n; i++) {
                System.out.print("Nhap arr[" + i + "]: ");
                arr[i] = sc.nextInt();
            }

            // Hien thi mang ban dau
            System.out.println("Mang ban dau: " + Arrays.toString(arr));

            // Dao nguoc mang
            for (int i = 0; i < n / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[n - i - 1];
                arr[n - i - 1] = temp;
            }

            // Hien thi mang sau khi dao nguoc
            System.out.println("Mang sau khi dao nguoc: " + Arrays.toString(arr));
        }
        // Ex5
        System.out.println("Ex5");
        // Nhap so hang va so cot
        System.out.print("Nhap so hang: ");
        int rows = sc.nextInt();

        System.out.print("Nhap so cot: ");
        int cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Kich thuoc mang khong hop le!");
        } else {
            // Khoi tao mang hai chieu
            int[][] arr = new int[rows][cols];

            // Nhap gia tri cho mang
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Nhap arr[" + i + "][" + j + "]: ");
                    arr[i][j] = sc.nextInt();
                }
            }

            // Khoi tao bien tinh tong
            int tongChan = 0;
            int tongLe = 0;

            // Duyet mang va tinh tong
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (arr[i][j] % 2 == 0) {
                        tongChan += arr[i][j];
                    } else {
                        tongLe += arr[i][j];
                    }
                }
            }

            // Hien thi ket qua
            System.out.println("Tong cac so chan: " + tongChan);
            System.out.println("Tong cac so le: " + tongLe);
        }
        // Ex6
        System.out.println("Ex6");


    }
}
