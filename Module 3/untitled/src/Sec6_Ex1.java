import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Sec6_Ex1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        boolean run = true;
        double[] scores = new double[1000];
        int current = 0;
        do {
            System.out.printf("\n******************QUẢN LÝ ĐIỂM SV****************" +
                    "1.Nhập danh sách điểm sinh viên\n" +
                    "2.In danh sách điểm\n" +
                    "3.Tính điểm trung bình của các sinh viên\n" +
                    "4.Tìm điểm cao nhất và thấp nhất\n" +
                    "5.Đếm số lượng sinh viên đạt và trượt\n" +
                    "6.Sắp xếp điểm tăng dần\n" +
                    "7.Thống kê số lượng sinh viên giỏi và xuất sắc\n" +
                    "8.Thoát" +
                    "*************************************************************");
            System.out.print("\nNhập lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                        // Nhập danh sách điểm sinh viên
                    System.out.print("Nhập số lượng sinh viên muốn nhập điểm: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                for(int i=0; i<n;i++) {
                    double myScores = 0;
                    do {
                        System.out.printf("Nhập điểm của sinh viên thứ %d: ", current+1);

                        try {
                            myScores = Double.parseDouble(sc.nextLine());
                            if(myScores>10 || myScores<0) {
                                System.out.println("Có lỗi. Điểm không thể nhỏ hơn 0 hoặc lớn hơn 10");
                            }
                        } catch (NumberFormatException e) {
                            System.out.print("Lỗi định dang. ");
                            myScores = -1;
                        }

                    } while (myScores>10 || myScores<0);
                    scores[current] = myScores;
                    current++;
                }
                    System.out.println("Nhập danh sách điểm thành công!");
                System.out.print("Danh sách điểm hiện tại là: ");
                printList(scores,current);
                    break;
                case 2:
                    // In danh sách điểm
                    System.out.print("Danh sách điểm hiện tại là: ");
                    printList(scores,current);
                    break;
                case 3:
                    // Tính điểm trung bình của các sinh viên
                    double total = 0;
                    if(current>0) {
                        for(int i=0; i<current; i++) {
                            total += scores[i];
                        };
                        double sum = total/current;
                        System.out.printf("Điểm trung bình của các sinh viên là: %f",sum);
                    } else {
                        System.out.println("Điểm của sinh viên chưa được nhập.");
                    }
                    break;
                case 4:
                    // Tìm điểm cao nhất và thấp nhất
                    Double max = scores[0];
                    Double min = scores[0];
                    for(int i =1; i<current;i++) {
                        if(max <scores[i]) {
                            max = scores[i];
                        }
                        if(min>scores[i]) {
                            min=scores[i];
                        }
                    }
                    System.out.printf("Điểm cao nhất là: %.2f. Điểm thấp nhất là: %.2f.",max,min);
                    break;
                case 5:
                    // Đếm số lượng sinh viên đạt và trượt
                    int pass = 0;
                    for(int i=0;i<current;i++) {
                        if(scores[i]>5) {
                            pass++;
                        }
                    }
                    int unPass = current-pass;
                    System.out.printf("Số lượng sinh viên đạt là: %d. Số lượng sinh viên trượt là: %d",pass,unPass);
                    break;
                case 6:
                    // Sắp xếp điểm tăng dần
                    for(int i=0;i<current;i++) {
                        for(int j=0; j<current-i-1;j++) {
                            if(scores[j]>scores[j+1]) {
                                double temp = scores[j];
                                scores[j]=scores[j+1];
                                scores[j+1]=temp;
                            }
                        }
                    }
                    System.out.print("Danh sách điểm sau sắp xếp là: ");
                    printList(scores,current);
                    break;
                case 7:
                    // Thống kê số lượng sinh viên giỏi và xuất sắc
                    int gioi = 0;
                    for(int i = 0; i<current;i++) {
                        if(scores[i] >=8.0) {
                            gioi++;
                        }
                    }
                    System.out.println("Có %d học sinh giỏi và xuất sắc.");
                    break;
                case 8:
                    // Thoát
                    System.out.println("Cảm ơn đã sử dụng chương trình!!!");
                    run = false;
                    break;
                default:
                    System.out.println("Có lỗi xảy ra. Vui lòng nhập lại.");
            }

        } while (run == true);

    }
    public static void printList(double[] arr, int numbers) {
            for(int i=0;i<numbers;i++) {
                System.out.print(" "+ arr[i]+",");;
            }
    }
}
