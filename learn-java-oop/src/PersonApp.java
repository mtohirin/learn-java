public class PersonApp {
    static void main() {
        Person person1 = new Person("Irin","Ciamis");

        System.out.println(person1.name);
        System.out.println(person1.address);
        System.out.println(person1.country);


        person1.sayHello("Kouji");

        Person person2 = new Person("Muichiro","Shibuya");
        Person person3;
        person3 = new Person("Ayano","Tokyo");
        person3.sayHello("Icarus");
    }
}
