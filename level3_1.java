import java.util.Arrays;

public class level3_1 {

    // a) Count digits
    public static int countDigits(int num) {
        return String.valueOf(num).length();
    }

    // a) Store digits in array
    public static int[] storeDigits(int num) {
        String str = String.valueOf(num);
        int[] digits = new int[str.length()];

        for (int i = 0; i < str.length(); i++) {
            digits[i] = str.charAt(i) - '0';
        }
        return digits;
    }

    // b) Reverse digits array
    public static int[] reverseArray(int[] arr) {
        int[] reversed = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    // c) Compare two arrays
    public static boolean compareArrays(int[] arr1, int[] arr2) {
        return Arrays.equals(arr1, arr2);
    }

    // d) Check palindrome
    public static boolean isPalindrome(int num) {
        int[] original = storeDigits(num);
        int[] reversed = reverseArray(original);
        return compareArrays(original, reversed);
    }

    // e) Check duck number
    public static boolean isDuckNumber(int num) {
        String str = String.valueOf(num);

        // ignore leading zero case
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == '0') {
                return true;
            }
        }
        return false;
    }

    // Main method
    public static void main(String[] args) {
        int number = 12021;

        System.out.println("Number: " + number);

        int count = countDigits(number);
        System.out.println("Digit count: " + count);

        int[] digits = storeDigits(number);
        System.out.println("Digits array: " + Arrays.toString(digits));

        int[] reversed = reverseArray(digits);
        System.out.println("Reversed array: " + Arrays.toString(reversed));

        boolean isEqual = compareArrays(digits, reversed);
        System.out.println("Arrays equal: " + isEqual);

        System.out.println("Is Palindrome: " + isPalindrome(number));

        System.out.println("Is Duck Number: " + isDuckNumber(number));
    }
}