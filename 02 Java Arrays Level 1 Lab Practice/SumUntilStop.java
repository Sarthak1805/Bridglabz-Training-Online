import java.util.Scanner;

public class SumUntilStop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] values = new double[10];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == 10) {
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double input = scanner.nextDouble();
            if (input <= 0) {
                break;
            }
            values[index] = input;
            index++;
        }

        System.out.print("Entered numbers: ");
        for (int i = 0; i < index; i++) {
            System.out.print(values[i] + (i < index - 1 ? ", " : ""));
            total += values[i];
        }
        System.out.println();
        System.out.println("Total sum = " + total);

        scanner.close();
    }
}