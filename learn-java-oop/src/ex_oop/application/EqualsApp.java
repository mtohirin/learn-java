package ex_oop.application;

public class EqualsApp {
    static void main() {
        String first = "Muhamad";
        first = first + " " + "Tohirin";
        System.out.println(first);

        String second = "Muhamad Tohirin";
        System.out.println(second);

        System.out.println(first == second);
        System.out.println(first.equals(second));

        String third = "Muhamad Tohirin";
        System.out.println(second == third);
        System.out.println(second.equals(third));

    }
}

