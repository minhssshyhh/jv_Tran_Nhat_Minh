import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ban kinh hinh tron: ");
        double radius = sc.nextDouble();
        Shape circle = new Circle(radius);

        System.out.print("Chieu rong hinh chu nhat: ");
        double width = sc.nextDouble();
        System.out.print("Chieu dai hinh chu nhat: ");
        double length = sc.nextDouble();
        Shape rectangle = new Rectangle(width, length);

        System.out.print("Canh hinh vuong: ");
        double side = sc.nextDouble();
        Shape square = new Square(side);

        System.out.println("Chu vi hinh tron: " + circle.chuvi());
        System.out.println("Dien tich hinh tron: " + circle.area());
        System.out.println("Chu vi hinh chu nhat: " + rectangle.chuvi());
        System.out.println("Dien tich hinh chu nhat: " + rectangle.area());
        System.out.println("Chu vi hinh vuong: " + square.chuvi());
        System.out.println("Dien tich hinh vuong: " + square.area());
        sc.close();
    }
}