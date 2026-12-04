package Sec7_Ex1;

public class rectangle {
    private double length;
    private double width;

    public rectangle() {
        length = 1;
        width = 1;
    }
    public rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    public double getArea() {
        return length*width;
    }
    public double getPerimeter() {
        return (length+width)*2;
    }
    public void display() {
        System.out.println("Chieu dai HCN: "+length);
        System.out.println("Chieu rong HCN: "+width);
        System.out.println("Chu vi HCN: "+getArea());
        System.out.println("Dien tich HCN: "+getPerimeter());

    }

}
