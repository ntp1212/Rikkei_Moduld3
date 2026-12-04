package Sec7_Ex2;

public class book {
    private String title;
    private String author;
    private Double price;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        if(price >= 0) {
            this.price=price;
        } else {
            System.out.println("Gia sach khong duoc am.");
        }
    }
}
