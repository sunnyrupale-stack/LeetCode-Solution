class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> list = new ArrayList<>();
        int r = matrix.length, c = matrix[0].length;

        int bottom = 0, top = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (bottom <= top && left <= right) {

            for (int i = left; i <= right; i++)
                list.add(matrix[bottom][i]);
            bottom++;

            for (int i = bottom; i <= top; i++)
                list.add(matrix[i][right]);
            right--;

            if (bottom <= top) {
                for (int i = right; i >= left; i--)
                    list.add(matrix[top][i]);
                top--;
            }

            if (left <= right) {
                for (int i = top; i >= bottom; i--)
                    list.add(matrix[i][left]);
                left++;
            }
        }

        return list;
    }
}