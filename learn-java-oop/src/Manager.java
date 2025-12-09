 class Manager extends Employee{


    Manager (String name) {
        this.name = name;
    }

    void sayHello(String name){
        System.out.println("Hello " + name + ", My Name is Manager " + this.name);
    }
}
