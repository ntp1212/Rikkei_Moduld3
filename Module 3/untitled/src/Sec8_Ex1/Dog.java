package Sec8_Ex1;

public class Dog extends Animals{
    private String breed;
    public Dog(String name, int age, String breed) {
        super(name,age);
    }
    public String makeSound() {
               return ("Sound:Woof Woof");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Bredd: "+breed);
    }
}
