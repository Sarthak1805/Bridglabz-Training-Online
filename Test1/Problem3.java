import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of airport visitors: ");
        int n1 = sc.nextInt();
        int[] airport = new int[n1];
        System.out.println("Enter airport visitor IDs:");
        for (int i = 0; i < n1; i++) {
            airport[i] = sc.nextInt();
        }

        System.out.print("Enter number of citymall visitors: ");
        int n2 = sc.nextInt();
        int[] citymall = new int[n2];
        System.out.println("Enter citymall visitor IDs:");
        for (int i = 0; i < n2; i++) {
            citymall[i] = sc.nextInt();
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < airport.length; i++) {
            for (int j = 0; j < citymall.length; j++) {
                if (airport[i] == citymall[j]) {
                    if (!result.contains(airport[i])) {
                        result.add(airport[i]);
                    }
                    break;
                }
            }
        }

        System.out.println("Both branch visitors: " + result);
        sc.close();
    }
}