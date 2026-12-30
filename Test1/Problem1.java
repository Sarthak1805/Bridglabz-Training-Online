import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of vehicles: ");
        int n = Integer.parseInt(scanner.nextLine().trim());

        List<String> codes = new ArrayList<>();
        List<Integer> mileages = new ArrayList<>();

        Map<String, Integer> categoryCounts = new HashMap<>();
        categoryCounts.put("Bus", 0);
        categoryCounts.put("Truck", 0);

        System.out.println("Enter each vehicle as: Category Code Mileage");
        for (int i = 0; i < n; i++) {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            String category = parts[0];
            String code = parts[1];
            int mileageKm = Integer.parseInt(parts[2]);

            codes.add(code);
            mileages.add(mileageKm);

            categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
        }

        int size = mileages.size();
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1 - i; j++) {
                if (mileages.get(j) > mileages.get(j + 1)) {
                  int tempMileage = mileages.get(j);
                  mileages.set(j, mileages.get(j + 1));
                  mileages.set(j + 1, tempMileage);

                  String tempCode = codes.get(j);
                  codes.set(j, codes.get(j + 1));
                  codes.set(j + 1, tempCode);
                }
            }
        }

        System.out.println(" Buses: " + categoryCounts.get("Bus") + "  Trucks: " + categoryCounts.get("Truck"));
       
       for (int i = 0; i < size; i++) {
           System.out.printf("%d. [%s] %d km%n", i + 1, codes.get(i), mileages.get(i));
        }
    }
}