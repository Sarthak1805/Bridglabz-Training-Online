import java.util.*;

public class problem4 {
    public static void main(String[] args) {
        int[] tags = {3, 1, 3, 2, 1, 3, 4};
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int t : tags) {
            map.put(t, map.getOrDefault(t, 0) + 1);
        }

        for (int t : tags) {
            if (map.get(t) > 0) {
                System.out.println(t + " -> " + map.get(t) + " player(s)");
                map.put(t, 0);
            }
        }
    }
}