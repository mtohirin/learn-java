package ex_oop.application;

import ex_oop.data.Avanza;
import ex_oop.data.Car;

public class CarApp {
    static void main() {

        Car car = new Avanza();
        System.out.println(car.getTier());
        car.drive();
    }
}
