package ex_oop.application;

import static ex_oop.data.Application.PROCESSORS;
import static ex_oop.data.Constant.*;
import ex_oop.data.Country;
import ex_oop.util.MathUtil;

public class StaticApp {
    static void main() {
        System.out.println(APPLICATION);
        System.out.println(VERSION);
        System.out.println(
                MathUtil.sum(1,1,1,1,1)
        );
        Country.City city = new Country.City();
        city.setName("Ciamis");
        System.out.println(city.getName());
        System.out.println(PROCESSORS);
    }
}
