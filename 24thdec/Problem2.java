import java.util.Arrays;

public class Problem2 {
    public static void main(String[] args) {
        int[][] g = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = g.length;

        
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int temp = g[r][c];
                g[r][c] = g[c][r];
                g[c][r] = temp;
            }
        }

        
        for (int r = 0; r < n; r++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = g[r][left];
                g[r][left] = g[r][right];
                g[r][right] = temp;
                left++;
                right--;
            }
        }

      
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print(g[r][c] + " ");
            }
            System.out.println();
        }
    }
}