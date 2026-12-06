package Sec8_Ex1;

import java.util.ArrayList;

public class main {
    static void main(String[] args) {
        ArrayList<Animals> animalList = new ArrayList<>();
        animalList.add(new Dog("Buddy", 3, "Golden Retriever"));
        animalList.add(new Dog("Max", 5, "Husky"));
        animalList.add(new Cat("Mimi", 2, "White"));
        animalList.add(new Cat("Luna", 1, "Black"));
        for(Animals animal : animalList) {
            System.out.println("***********************");
            animal.displayInfo();
            System.out.println(animal.makeSound());
        }

    }
}
