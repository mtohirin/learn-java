package ex_oop.data;

public class ProduckApp {
    static void main() {
        Produck produck = new Produck("Thinkpad",18_000_000);
        System.out.println(produck.name);
        System.out.println(produck.price);
        System.out.println(produck);
        Produck produck2 = new Produck("Thinkpad",18_000_000);

        System.out.println(produck.equals(produck2));
        System.out.println(produck.hashCode() == produck2.hashCode());
    }
}
