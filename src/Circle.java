public class Circle extends Shape{

    static final double  PI = 3.14159;
    private double  r;

    public Circle() {
    }

    public Circle(double r) {
        this.r = r;
    }

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }

    @Override
    public double getPerimeter() {
        System.out.print("P = ");
        return (r * 2) * PI;
    }

    @Override
    public String toString() {
        return "Circle: " +
                "\nr = " + r + " см";
    }
}
