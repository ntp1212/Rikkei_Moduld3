package Sec8_Ex2;

public class main {
    static void main(String[] args) {
        Car car = new Car("Toyota", 180);
        Bike bike = new Bike("Honda", 120);
        System.out.println("********Car info**********");
        car.start();
        car.displayInfo();
        System.out.println("**********Bike info**********");
        bike.start();
        bike.displayInfo();
    }
}
