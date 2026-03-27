import java.util.Scanner;

public class level2_1 {

    // Recursive method
    public static int sumRecursive(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sumRecursive(n - 1);
    }

    // Formula method
    public static int sumFormula(int n) {
        return (n * (n + 1)) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();

        // Check natural number
        if (n <= 0) {
            System.out.println("Please enter a valid natural number (greater than 0).");
            return;
        }

        // Method calls
        int sumRec = sumRecursive(n);
        int sumForm = sumFormula(n);

        // Output results
        System.out.println("Sum using Recursion: " + sumRec);
        System.out.println("Sum using Formula: " + sumForm);

        // Comparison
        if (sumRec == sumForm) {
            System.out.println("Both results are correct and equal.");
        } else {
            System.out.println("Results do not match.");
        }

        sc.close();
    }
}