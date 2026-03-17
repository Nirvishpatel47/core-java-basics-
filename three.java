import java.util.Scanner;

class Calculator {
    int add(int x, int y) {
        return x + y;
    }
    int sub(int x, int y) {
        return x - y;
    }
    int mul(int x, int y) {
        return x * y;
    }
    int div(int x, int y) {
        return x / y;
    }
}
public class three {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator cal = new Calculator();
        System.out.println("Enter X: ");
        int x = sc.nextInt();
        System.out.println("Enter y: ");
        int y = sc.nextInt();
        System.out.println("1.Add  2.Sub  3.Mul  4.Div");
        System.out.println("Choose: ");
        int choosen = sc.nextInt();
        switch (choosen) {
            case 1:
                System.out.println("Result: " + cal.add(x, y));
                break;
            case 2:
                System.out.println("Result: " + cal.sub(x, y));
                break;
            case 3:
                System.out.println("Result: " + cal.mul(x, y));
                break;
            case 4:
                if (y!=0) 
                    System.out.println("Result: " + cal.div(x, y));
                else
                    System.out.println("Cannot divide by zero");
                break;
            default:
                System.out.println("Invalid Choice.");
        }
        sc.close();
    }
}
