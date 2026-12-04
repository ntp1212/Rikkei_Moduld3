
package Sec7_Ex4;

import java.util.ArrayList;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Tạo danh sách sinh viên
        ArrayList<student> students = new ArrayList<>();

        students.add(new student("An", 20, "Java01", 8.5));
        students.add(new student("Binh", 21, "Java02", 7.0));
        students.add(new student("Cuong", 19, "Java01", 9.0));
        students.add(new student("Dung", 20, "Java03", 6.5));
        students.add(new student("Hoa", 22, "Java02", 5.5));

        // 2. Nhập điểm min
        System.out.print("Nhập điểm min: ");
        double min = Double.parseDouble(sc.nextLine());

        // 3. Nhập điểm max
        System.out.print("Nhập điểm max: ");
        double max = Double.parseDouble(sc.nextLine());

        // 4. Kiểm tra khoảng điểm
        boolean found = false;

        if (min > max) {

            System.out.println("Khoảng điểm không hợp lệ!");

        } else {

            System.out.println("\nDanh sách sinh viên có điểm từ "
                    + min + " đến " + max + ":");

            // 5. Duyệt danh sách sinh viên
            for (student student : students) {

                if (student.getAvgScore() >= min &&
                        student.getAvgScore() <= max) {

                    student.displayInfo();
                    found = true;
                }
            }

            // 6. Kiểm tra kết quả
            if (!found) {
                System.out.println("Không tìm thấy sinh viên phù hợp!");
            }
        }

        sc.close();
    }
}
