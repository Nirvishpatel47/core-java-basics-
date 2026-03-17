import java.util.Scanner;

public class two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Numeric Value: ");
        int num = sc.nextInt();
        int orginal = num;
        int rev = 0;
        while (num > 0) {
            int temp = num % 10;
            rev = rev * 10 + temp;
            num = num / 10;
        }
        if (orginal == rev) {
            System.out.println("Number is Palindrome");
        }
        else {
            System.out.println("Number is not Palindrome");
        }
        sc.close();
    }
}
