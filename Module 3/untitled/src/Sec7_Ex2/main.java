package Sec7_Ex2;

public class main {
    static void main() {
        book b1 =new book();
        b1.setTitle("Java Programming");
        b1.setAuthor("John Doe");
        b1.setPrice(29.99);
        System.out.println("Tieu de: "+b1.getTitle());
        System.out.println("Tac gia: "+b1.getAuthor());
        System.out.println("Gia: "+b1.getPrice());
        System.out.println("**********Thay doi gia**********");
        b1.setPrice(35.50);
        System.out.println("Gia sau thay doi: "+b1.getPrice());
        System.out.println("*************Thay gia khong hop le************");
        b1.setPrice(-8.00);

    }
}
