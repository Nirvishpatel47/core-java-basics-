import java.util.Scanner;

abstract class Shape {
    abstract void area();
}

class Rectangle extends Shape {
    int l, b;

    Rectangle(int l, int b) {
        this.l = l;
        this.b = b;
    }

    void area() {
        System.out.println("Area is: " + (l * b));
    }
}

class Circle extends Shape {
    int r;

    Circle(int r) {
        this.r = r;
    }

    void area() {
        System.out.println("Area is: " + (3.14 * r * r));
    }
}

class Triangle extends Shape {
    int b, h;

    Triangle(int b, int h) {
        this.b = b;
        this.h = h;
    }

    void area() {
        System.out.println("Area is: " + (0.5 * b * h));
    }
}

public class Ten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Rectangle  2. Circle  3. Triangle");
        int choice = sc.nextInt();

        Shape s;

        if (choice == 1) {
            int l = sc.nextInt();
            int b = sc.nextInt();
            s = new Rectangle(l, b);
        } else if (choice == 2) {
            int r = sc.nextInt();
            s = new Circle(r);
        } else {
            int b = sc.nextInt();
            int h = sc.nextInt();
            s = new Triangle(b, h);
        }

        s.area();
        sc.close();
    }
}