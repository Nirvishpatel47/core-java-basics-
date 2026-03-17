import java.util.Scanner;

interface Shape {
    double getParameter();
    double getArea();
}

class Circle implements Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    public double getArea() {
        return 3.14 * r * r;
    }

    public double getParameter() {
        return 2 * 3.14 * r;
    }
}

class Rectangle implements Shape {
    double l, b;

    Rectangle(double l, double b) {
        this.l = l;
        this.b = b;
    }

    public double getArea() {
        return l * b;
    }

    public double getParameter() {
        return 2 * (l + b);
    }
}

public class four {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Circle  2. Rectangle");
        System.out.print("Choose shape: ");
        int choice = sc.nextInt();

        Shape s;  

        if (choice == 1) {
            System.out.print("Enter radius: ");
            double r = sc.nextDouble();
            s = new Circle(r);
        } else {
            System.out.print("Enter length: ");
            double l = sc.nextDouble();
            System.out.print("Enter breadth: ");
            double b = sc.nextDouble();
            s = new Rectangle(l, b);
        }

        System.out.println("Area: " + s.getArea());
        System.out.println("Perimeter: " + s.getParameter());

        sc.close();
    }
}