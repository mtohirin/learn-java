package ex_oop.application;

import ex_oop.data.*;

public class Application {
    static void main() {
        Produck produck = new Produck("Macc Book Pro",30_000_000);
        System.out.println(produck.name);
        System.out.println(produck.price);
    }


}
