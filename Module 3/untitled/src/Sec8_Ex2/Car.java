package Sec8_Ex2;

public class Car extends Vehicle{
    public Car(String name, int speed) {
        super(name, speed);
    }
    @Override
    public void displayInfo(){
        System.out.println("Loai phuong tien: Xe hoi");
        System.out.println("Ten xe: " + getName());
        System.out.println("Toc do: " + getSpeed() + " km/h");
    }

}
