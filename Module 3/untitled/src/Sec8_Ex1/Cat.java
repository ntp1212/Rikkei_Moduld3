package Sec8_Ex1;

public class Cat extends Animals{
    private String furColor;

    public Cat(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }

    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    public String makeSound() {
        return ("Sound: Meow Meow");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Fur color: "+ furColor);
    }

}
