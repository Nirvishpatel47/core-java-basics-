import java.util.Scanner;

public class Eleven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int maxIf;

        if (a > b && a > c) {
            maxIf = a;
        } else if (b > c) {
            maxIf = b;
        } else {
            maxIf = c;
        }

        int maxTernary = (a > b) ? (a > c ? a : c)
                                : (b > c ? b : c);

        System.out.println("Max using if-else = " + maxIf);
        System.out.println("Max using ternary = " + maxTernary);

        sc.close();
    }
}