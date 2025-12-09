public class ShapApp {
    static void main() {

        Shape shape = new Shape();
        System.out.println(shape.getCorner());

        Rectangle rectangle = new Rectangle();
        System.out.println(rectangle.getCorner());
        System.out.println(rectangle.getParentCorner());
    }
}
