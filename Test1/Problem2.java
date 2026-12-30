import java.util.Scanner;

public class Problem2 {

    private static int countCrates(int tiers) {
        if (tiers <= 0) {
            return 0;
        }
        return tiers + countCrates(tiers - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter fruit (Apples / Oranges): ");
        String fruit = scanner.nextLine().trim();

        System.out.print("Enter number of tiers: ");
        int tiers = Integer.parseInt(scanner.nextLine().trim());

        double rate;
        if (fruit.equals("Apples")) {
            rate = 250.00;
        } else if (fruit.equals("Oranges")) {
            rate = 180.00;
        } else {
            rate = 0.0;
        }

        int totalCrates = countCrates(tiers);
        double totalValue = totalCrates * rate;

        //print saparately
        System.out.println("Total crates: " + totalCrates);
        System.out.printf("Total value: %.2f%n", totalValue);

    }
}