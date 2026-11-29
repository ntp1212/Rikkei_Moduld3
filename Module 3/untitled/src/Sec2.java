import java.util.Scanner;

public class Sec2 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        // Ex1
        System.out.println("Ex1");
        System.out.print("Nhập một số nguyên bất kì: ");

        int checkNumber = sc.nextInt();
        if(checkNumber == 0) {
            System.out.println("Số không phải chẵn cũng không phải lẻ\n");
        } else if (checkNumber % 2 == 0) {
            System.out.printf("Số %d là số chẵn\n",checkNumber);
        } else {
            System.out.printf("Số %d là số lẻ\n",checkNumber);
        }
        // Ex2
        System.out.println("Ex2");
        System.out.print("Nhập một số nguyên từ 1 đến 7: ");

        int check = sc.nextInt();
        switch (check) {
            case 1:
                System.out.println("Chủ nhật\n");
                break;
            case 2:
                System.out.println("Thứ hai\n");
                break;
            case 3:
                System.out.println("Thứ ba\n");
                break;
            case 4:
                System.out.println("Thứ tư\n");
                break;
            case 5:
                System.out.println("Thứ năm\n");
                break;
            case 6:
                System.out.println("Thứ sáu\n");
                break;
            case 7:
                System.out.println("Thứ bảy\n");
                break;
            default:
                System.out.println("Số nhập vào không hợp lệ\n");
        }

        // Ex3
        System.out.println("Ex3");
        System.out.print("Vui lòng nhập 1 số nguyên dương: ");
        int n = sc.nextInt();
        int sum = 0;
        if(n <= 0) {
            System.out.println("Số nhập vào không hợp lệ");
        }
        else {
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println("Sum of 1 to " + n + ": \n" + sum);
        }
        // Ex4
        System.out.println("Ex4");
        boolean check4 = false;
        int age = 0;
        do {
            System.out.print("Nhập tuổi của bạn: ");
            String input = sc.nextLine();

            try {
                age = Integer.parseInt(input);
                if (age > 0) {
                    check4 = true;
                } else {
                    System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
            }
        } while (!check4);
        System.out.println("Tuổi của bạn là " + age + " !\n");
        // Ex5
        System.out.println("Ex5");
        int number = 0;
        boolean check5 = false;
        do {
            System.out.print("Nhập 1 số nguyên từ 1 đến 12: ");
            String input = sc.nextLine();
            try {
                number = Integer.parseInt(input);
                if (number>0 && number <= 12)
                {
                    check5 = true;
                } else {
                    System.out.print("Tháng không hợp lệ.  ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Lỗi định dang. ");
            }
        } while(!check5);
        switch (number) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                System.out.printf("Tháng %d có 31 ngày\n",number);
                break;
            case 4: case 6: case 9: case 11:
                System.out.printf("Tháng %d có 30 ngày\n",number);
                break;
            case 2:
                System.out.printf("Tháng %d có 28 hoặc 29 ngày\n",number);
        }
        //Ex7
        System.out.println("Ex7");
        System.out.printf("Vui long nhap 3 canh cua tam giac: ");
        int canh1 = sc.nextInt();
        int canh2 = sc.nextInt();
        int canh3 = sc.nextInt();
        boolean tamGiacVuong =
                (long) canh1 * canh1 + (long) canh2 *canh2 == (long) canh3 * canh3 ||
                (long) canh1 *canh1 + (long) canh3 * canh3 == (long) canh2 * canh2 ||
                (long) canh2 *canh2 + (long) canh3* canh3 == (long) canh1 *canh1;
        if ( canh1 + canh2 > canh3 && canh1 +canh3 > canh2 && canh2 +canh3 > canh1) {
            if (canh1 == canh2 && canh1 == canh3) {
                System.out.println("Đây là 1 tam giác đều");
            } else if (canh1 == canh2 || canh2 == canh3 || canh1 == canh3) {
                System.out.println("Đây là 1 tam giác cân");
            } else if (tamGiacVuong) {
                System.out.println("Đây là 1 tam giác vuông");
            } else {
                System.out.println("Đây là 1 tam giác thường");
            };
        } else {
            System.out.println(" Đây không phải là tam giác.");
        }
        // Ex9
        System.out.println("Ex9");
        System.out.print("Nhap so nguyen duong N: ");
        int n9 = sc.nextInt();

        System.out.println("Cac so Armstrong tu 0 den " + n9 + " la:");

        for (int i = 0; i <= n9; i++) {
            int temp = i;
            int soChuSo = 0;
            int tong = 0;

            // Dem so chu so
            int dem = temp;
            do {
                soChuSo++;
                dem /= 10;
            } while (dem > 0);

            // Tinh tong cac chu so luy thua so chu so
            temp = i;
            do {
                int chuSo = temp % 10;
                tong += (int) Math.pow(chuSo, soChuSo);
                temp /= 10;
            } while (temp > 0);

            // Kiem tra so Armstrong
            if (tong == i) {
                System.out.println(i);
            }
        }
    }
}
