import java.util.Scanner;

public class level2_2 {

    // Method to check voting eligibility
    public boolean canStudentVote(int age) {
        if (age < 0) {
            return false; // Invalid age
        }
        return age >= 18;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentVoteChecker checker = new StudentVoteChecker();

        int[] ages = new int[10];

        // Input ages
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();
        }

        // Check eligibility
        for (int i = 0; i < ages.length; i++) {
            boolean canVote = checker.canStudentVote(ages[i]);

            if (ages[i] < 0) {
                System.out.println("Student " + (i + 1) + ": Invalid age");
            } else if (canVote) {
                System.out.println("Student " + (i + 1) + " (Age " + ages[i] + "): Can Vote");
            } else {
                System.out.println("Student " + (i + 1) + " (Age " + ages[i] + "): Cannot Vote");
            }
        }

        sc.close();
    }
}