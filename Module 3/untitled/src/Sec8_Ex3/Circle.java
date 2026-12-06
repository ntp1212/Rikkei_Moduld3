package Sec8_Ex3;

public class Circle implements Colorable{
    private double radius;
    private String color;
    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public Circle(double radius) {
        this.radius = radius;
    }
}
