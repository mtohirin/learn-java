package ex_oop.application;

import ex_oop.data.City;
import ex_oop.data.Location;

public class LocationApp {
    static void main() {

        //Location location = new Location();// Error
        City city = new City();
        city.name = "Jakarta";
        System.out.println(city.name);
    }
}
