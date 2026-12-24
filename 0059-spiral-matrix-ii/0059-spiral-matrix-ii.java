class Solution {
    public int[][] generateMatrix(int n) {
        
        int[][] matrix = new int[n][n];
        int count = 1;

        int bottom = 0, top = n - 1;
        int left = 0, right = n - 1;

        while (bottom <= top && left <= right) {

            for (int i = left; i <= right; i++)
                matrix[bottom][i] = count++;
            bottom++;

            for (int i = bottom; i <= top; i++)
                matrix[i][right] = count++;
            right--;

            if (bottom <= top) {
                for (int i = right; i >= left; i--)
                    matrix[top][i] = count++;
                top--;
            }

            if (left <= right) {
                for (int i = top; i >= bottom; i--)
                    matrix[i][left] = count++;
                left++;
            }
        }
        return matrix;
    }
}