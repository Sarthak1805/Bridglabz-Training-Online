import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = Math.abs(scanner.nextLong());

        long temp = number;
        int count = (temp == 0) ? 1 : 0;
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        for (int d = 0; d < 10; d++) {
            System.out.println("Digit " + d + " frequency = " + frequency[d]);
        }

        scanner.close();
    }
}