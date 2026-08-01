public class Square implements Shape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double chuvi() {
        return 4 * side;
    }

    @Override
    public double area() {
        return side * side;
    }
}