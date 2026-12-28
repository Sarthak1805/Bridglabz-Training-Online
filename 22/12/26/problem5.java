import java.util.Arrays;

public class problem5 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        int k = 2;
        int n = arr.length;
        int[] ans = new int[n];

        if (n > 0) {
            k = k % n;
            for (int i = 0; i < n; i++) {
                ans[(i + n - k) % n] = arr[i];
            }
        }

        System.out.println("Updated Shelf: " + Arrays.toString(ans));
    }
}