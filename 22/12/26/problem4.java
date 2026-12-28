public class problem4 {
    public static void main(String[] args) {
        int[][] grid = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int n = grid.length;
        int primary = 0;
        int secondary = 0;

        for (int i = 0; i < n; i++) {
            primary += grid[i][i];
            secondary += grid[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal : " + primary);
        System.out.println("Secondary Diagonal: " + secondary);
    }
}