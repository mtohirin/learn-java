package ex_oop.application;

import ex_oop.data.Animal;
import ex_oop.data.Cat;

public class AnimalApp {
    static void main() {
        Animal animal = new Cat();
        animal.name = "Puss";
        animal.run();
    }
}
