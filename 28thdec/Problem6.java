public class Problem6 {
    public static void main(String[] args) {
        int[][] grid = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        int borderSum = 0;
        int interiorSum = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (r == 0 || r == grid.length - 1 || c == 0 || c == grid[r].length - 1) {
                    borderSum += grid[r][c];
                } else {
                    interiorSum += grid[r][c];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum : " + interiorSum);
    }
}