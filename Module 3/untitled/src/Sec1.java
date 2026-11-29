import java.util.Scanner;

public class Sec1 {
    static void main() {
        // Ex1
        System.out.println("Ex1");
        System.out.println("Hello, Java!");

        // Ex2
        System.out.println("Ex2");
        System.out.printf("Tên tôi là %s, tôi %s tuổi, hiện tại đang học tại PTIT-HCM. Quê ở %s\n","Nguyễn Thị Phương","27","Hà Nội");
        // Ex3
        System.out.println("Ex3");
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập bán kính hình tròn:");
        double r = sc.nextDouble();
        final float  PI = 3.14f;
        double dienTichTron = PI*r*r;
        System.out.printf("Diện tích hình tròn có bán kính %f là %.2f", r, dienTichTron);
        // Ex4
        System.out.println("Ex4");
        int a = 5;
        int b = 3;
        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        double quotient = (double) a/b;
        System.out.printf(
                "Tổng 2 số a+b = %d\nHiệu 2 số a-b = %d\nTích 2 số a*b = %d\nThương 2 số a/b = %.2f",
                sum,difference,product,quotient);
        // Ex5
        System.out.println("Ex5");

        System.out.println("Vui lòng nhập tử số của phân số thứ nhất:");
        int a5 = sc.nextInt();
        System.out.println("Vui lòng nhập mẫu số của phân số thứ nhất:");
        int b5 = sc.nextInt();
        System.out.println("Vui lòng nhập tử số của phân số thứ hai:");
        int c5 = sc.nextInt();
        System.out.println("Vui lòng nhập tử số của phân số thứ hai:");
        int d5 = sc.nextInt();
        int numerator = (a5*d5 + c5*b5);
        int denominator = b5*d5;
        System.out.printf("Tổng hai phân số là : %d/%d\n",numerator,denominator);
        // Ex6
        System.out.println("Ex6");
        System.out.print("Nhap chieu rong: ");
        float width = sc.nextFloat();
        System.out.print("Nhap chieu cao: ");
        float height = sc.nextFloat();
        float area = width * height;
        float circumference = 2 * (width + height);
        System.out.printf("Dien tich hinh chu nhat = %.2f%n", area);
        System.out.printf("Chu vi hinh chu nhat = %.2f%n", circumference);
    }
}
