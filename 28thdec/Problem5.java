import java.util.ArrayList;
import java.util.List;

public class Problem5{
    public static void main(String[] args) {
        int[] shelfA = {10, 20, 20, 30, 50};
        int[] shelfB = {20, 30, 30, 40, 50};

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < shelfA.length; i++) {
            for (int j = 0; j < shelfB.length; j++) {
                if (shelfA[i] == shelfB[j]) {
                    if (!result.contains(shelfA[i])) {
                        result.add(shelfA[i]);
                    }
                    break; 
                }
            }
        }

        System.out.println("Unique Shared Codes: " + result);
    }
}