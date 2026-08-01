public class Circle implements Shape {
    private double bankinh;

    public Circle(double bankinh) {
        this.bankinh = bankinh;
    }

    @Override
    public double chuvi() {
        return 2 * Math.PI * bankinh;
    }

    @Override
    public double area() {
        return Math.PI * bankinh * bankinh;
    }
}