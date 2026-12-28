class Solution {
    public void rotate(int[][] matrix) {
        List<Integer> temp = new ArrayList<>();
        int n = matrix.length - 1, m = matrix[0].length - 1;

        for(int i = 0; i <= n; i++){
            for(int j = 0; j <= m; j++ ){
                temp.add(matrix[i][j]);
            }
        }
        int idx = 0;
        for(int c = m; c >= 0; c--){
            for(int r = 0; r <= n; r++){
                matrix[r][c] = temp.get(idx++);
            }
        }
    }
}