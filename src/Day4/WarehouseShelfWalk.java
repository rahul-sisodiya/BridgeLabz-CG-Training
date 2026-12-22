package Day4;

import java.util.ArrayList;
import java.util.List;

public class WarehouseShelfWalk {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        List<Integer> spiralOrder = new ArrayList<>();

        int top = 0;
        int bottom = grid.length - 1;
        int left = 0;
        int right = grid[0].length - 1;

        while (top <= bottom && left <= right) {
            // Sweep top row left-to-right
            for (int i = left; i <= right; i++) {
                spiralOrder.add(grid[top][i]);
            }
            top++;

            // Sweep right column top-to-bottom
            for (int i = top; i <= bottom; i++) {
                spiralOrder.add(grid[i][right]);
            }
            right--;

            // Sweep bottom row right-to-left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    spiralOrder.add(grid[bottom][i]);
                }
                bottom--;
            }

            // Sweep left column bottom-to-top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    spiralOrder.add(grid[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + spiralOrder);
    }
}