public class Trapezoid extends Shape{

    private double a;
    private double b;
    private double c;

    public Trapezoid() {
    }

    public Trapezoid(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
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

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }

    @Override
    public double getPerimeter() {
        System.out.print("P = ");
        return a + b + (2 * c);
    }

    @Override
    public String toString() {
        return "Trapezoid: " +
                "\na = " + a +
                " см\nb = " + b +
                " см\nc = " + c + " см";
    }
}
