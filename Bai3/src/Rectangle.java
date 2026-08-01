public class Rectangle implements Shape {
    private double width;
    private double length;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double chuvi() {
        return 2 * (length + width);
    }

    @Override
    public double area() {
        return length * width;
    }
}