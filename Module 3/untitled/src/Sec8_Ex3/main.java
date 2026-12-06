package Sec8_Ex3;

public class main {
    static void main(String[] args) {
        Circle circle = new Circle(5);
        circle.setColor("Red");
        Rectangle rectangle = new Rectangle(10, 5);
        rectangle.setColor("Blue");
        Square square = new Square(6);
        square.setColor("Green");
        System.out.println("******* CIRCLE **************");
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Color: " + circle.getColor());
        System.out.println("***********RECTANGLE *******************");
        System.out.println("Length: "+rectangle.getLength());
        System.out.println("Width: "+rectangle.getWidth());
        System.out.println("Color: "+rectangle.getColor());
        System.out.println("***********SQUARE  *******************");
        System.out.println("Side: " + square.getSide());
        System.out.println("Color: " + square.getColor());

    }
}
