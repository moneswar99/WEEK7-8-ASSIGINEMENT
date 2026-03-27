import java.util.Scanner;

public class level1_3 {

    // Method to check number type
    public static int checkNumber(int num) {
        if (num > 0) {
            return 1;     // Positive
        } else if (num < 0) {
            return -1;    // Negative
        } else {
            return 0;     // Zero
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Method call
        int result = checkNumber(num);

        // Output based on return value
        if (result == 1) {
            System.out.println("The number is Positive");
        } else if (result == -1) {
            System.out.println("The number is Negative");
        } else {
            System.out.println("The number is Zero");
        }

        sc.close();
    }
}