import java.util.Scanner;

public class Sec3_Ex1 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        // Nhap thong tin khach hang
        System.out.print("Nhap ten khach hang: ");
        String tenKhachHang = sc.nextLine();

        System.out.print("Nhap ten san pham: ");
        String tenSanPham = sc.nextLine();

        System.out.print("Nhap gia san pham: ");
        double giaSanPham = sc.nextDouble();

        System.out.print("Nhap so luong mua: ");
        int soLuong = sc.nextInt();

        System.out.print("Khach co the thanh vien khong (true/false): ");
        boolean thanhVien = sc.nextBoolean();

        // Tinh tien
        double thanhTien = giaSanPham * soLuong;

        // Tinh giam gia
        double giamGia = 0;
        if (thanhVien) {
            giamGia = thanhTien * 0.10;
        }

        // Tinh VAT
        double tienVAT = (thanhTien - giamGia) * 0.08;

        // Tinh tong tien thanh toan
        double tongThanhToan = thanhTien - giamGia + tienVAT;

        // In hoa don
        System.out.println("\n========== HOA DON THANH TOAN ==========");
        System.out.println("Khach hang: " + tenKhachHang);
        System.out.println("San pham: " + tenSanPham);
        System.out.println("So luong: " + soLuong);

        System.out.printf("Don gia: %.2f VND%n", giaSanPham);
        System.out.printf("Thanh tien: %.2f VND%n", thanhTien);
        System.out.printf("Giam gia: %.2f VND%n", giamGia);
        System.out.printf("Tien VAT (8%%): %.2f VND%n", tienVAT);
        System.out.printf("Tong thanh toan: %.2f VND%n", tongThanhToan);

        System.out.println("========================================");

    }
}
