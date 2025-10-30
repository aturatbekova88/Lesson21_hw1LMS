public class Square extends Shape{

    private double a;

    public Square() {
    }

    public Square(double a) {
        this.a = a;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    @Override
    public double getPerimeter() {
        System.out.print("P = ");
        return a * 4;
    }

    @Override
    public String toString() {
        return "Square: " +
                "\na = " + a + " см";
    }
}
