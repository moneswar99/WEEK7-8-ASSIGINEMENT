import java.util.Scanner;

public class level1_2 {

    // Method to calculate maximum handshakes
    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Calling method
        int result = calculateHandshakes(n);

        // Output
        System.out.println("Maximum number of handshakes possible: " + result);

        sc.close();
    }
}