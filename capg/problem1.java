import java.util.Scanner;

public class problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double descriminant = b * b - 4 * a * c;

        if(descriminant > 0){
            double root1 = (-b + Math.sqrt(descriminant))/(2 * a);
            double root2 = (-b - Math.sqrt(descriminant))/(2 * a);
            System.out.println("root 1: " + root1);
            System.out.println("root 2: " + root2);
        }
        else if(descriminant == 0){
            double root = -b/(2 * a);
            System.out.println("root: " + root);
        }
        else{
            System.out.println("No real roots");
        }


      
    }
}