import java.util.Scanner;

public class problem6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a income: ");
        double income = scanner.nextDouble();

        double basetax = 0;

        if(income<= 300000){
            basetax = 0;
        }
        else if(income <= 700000){
            basetax = (income - 300000) * 0.05;
        }
        else if(income <= 1200000){
            basetax = (income - 700000) * 0.10;
            basetax += (700000 - 300000) * 0.05;
        }
        else {
            basetax = (income - 1200000) * 0.15;
            basetax += (1200000 - 700000) * 0.10;
            basetax += (700000 - 300000) * 0.05;
        }

        System.out.println("The base tax is: " + basetax);

        double cess = basetax * 0.024;
        System.out.println("The cess is: " + cess);

        double totalTax = basetax + cess;
        System.out.println("The total tax is: " + totalTax);

        double netIncome = income - totalTax;
        System.out.println("The net income is: " + netIncome);
    }
}