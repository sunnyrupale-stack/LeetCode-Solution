class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        ans.get(0).add(1);

        for (int r = 1; r < numRows; r++) {
            List<Integer> prevRow = ans.get(r-1);
            List<Integer> row = new ArrayList<>();
            row.add(1);

            for (int c = 1; c < r; c++) {
                row.add(prevRow.get(c-1) + prevRow.get(c));
            }
            row.add(1);
            ans.add(row);
        }

        return ans;
    }

}