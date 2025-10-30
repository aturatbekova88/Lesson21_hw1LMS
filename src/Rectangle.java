public class Rectangle extends Shape{

    private double a;
    private double b;

    public Rectangle() {
    }

    public Rectangle(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    @Override
    public double getPerimeter() {
        System.out.print("P = ");
        return (2 * a) + (2 * b);
    }

    @Override
    public String toString() {
        return "Rectangle: " +
                "\na = " + a +
                " см \nb = " + b + " см";
    }
}
