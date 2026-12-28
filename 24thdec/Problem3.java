public class Problem3 {
    public static void main (String[] args) {
        int[][] g = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int rows = g.length;
        int cols = g[0].length;
        boolean found = false;

        for (int r = 0; r < rows; r++) {
       
            int minVal = g[r][0];
            int minCol = 0;
            for (int c = 1; c < cols; c++) {
                if (g[r][c] < minVal) {
                    minVal = g[r][c];
                    minCol = c;
                }
            }

          
            boolean isColMax = true;
            for (int i = 0; i < rows; i++) {
                if (g[i][minCol] > minVal) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + minVal + " at (Row " + (r + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found");
        }
    }
}