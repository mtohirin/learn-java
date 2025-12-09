public class PolymorphismApp {
    static void main() {

        Employee employee = new Employee("Ayano");
        employee.sayHello("Icarus");

        employee = new Manager("Ayano");
        employee.sayHello("Icarus");

        employee = new VicePresident("Ayano");
        employee.sayHello("Icarus");

        sayHello(new Employee("Ayano"));
        sayHello(new Manager("Kouji"));
        sayHello(new VicePresident("Icarus"));
    }

    static void sayHello(Employee employee){
        if ( employee instanceof VicePresident){
            VicePresident vicePresident = (VicePresident) employee;
            System.out.println("Hello VP " + vicePresident.name);
        } else if ( employee instanceof Manager){
            Manager manager = (Manager) employee;
            System.out.println("Hello Manager " + manager.name);
        } else {
            System.out.println("Hello " + employee.name);
        }

    }
}
