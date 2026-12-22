import java.util.Scanner;

public class LoanRiskScreener {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        System.out.print("Enter credit score, annual income, debt ratio: ");
        int score = scanner.nextInt();
        double income = scanner.nextDouble();
        double debtRatio = scanner.nextDouble(); 

        String decision;
        if (score < 600) {
            decision = "Rejected";
        } else if (score >= 750 && debtRatio <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (score >= 600 && score <= 749 && debtRatio <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
        scanner.close();
    }
}