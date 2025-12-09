public class ParentApp {
    static void main() {
        Child child = new Child();
        child.name = "Irin";
        child.doIt();
        System.out.println(child.name);

        Parent parent = child;
        parent.name = "Ayanokouji";
        parent.doIt();
        System.out.println(parent.name);
    }
}
