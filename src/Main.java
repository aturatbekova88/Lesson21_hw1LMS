//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Shape shape1 = new Rectangle(4,5);
        System.out.println(shape1);
        System.out.println(shape1.getPerimeter() + " см");
        System.out.println();

        Shape shape2 = new Square(8);
        System.out.println(shape2);
        System.out.println(shape2.getPerimeter() + " см");
        System.out.println();

        Shape shape3 = new Triangle(3,5,7);
        System.out.println(shape3);
        System.out.println(shape3.getPerimeter() + " см");
        System.out.println();

        Shape shape4 = new Trapezoid(6,7,4);
        System.out.println(shape4);
        System.out.println(shape4.getPerimeter() + " см");
        System.out.println();

        Shape shape5 = new Circle(7);
        System.out.println(shape5);
        System.out.println(shape5.getPerimeter() + " см");
    }
}