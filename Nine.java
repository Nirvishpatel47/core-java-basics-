import java.util.Scanner;

class Shape {
    double area(float radius) {
        return 3.14 * radius * radius;
    }
    double area(float l, float b) {
        return l * b;
    }
}

public class Nine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shape s = new Shape();

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.print("Choose: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter radius: ");
            float r = sc.nextFloat();
            System.out.println("Area: " + s.area(r));
        } else if (choice == 2) {
            System.out.print("Enter length: ");
            float l = sc.nextFloat();
            System.out.print("Enter breadth: ");
            float b = sc.nextFloat();
            System.out.println("Area: " + s.area(l, b));
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
