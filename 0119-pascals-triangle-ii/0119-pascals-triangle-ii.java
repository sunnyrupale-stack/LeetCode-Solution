class Solution {
    public List<Integer> getRow(int r) {

        long val = 1;
        List<Integer> ans = new ArrayList<>();

        for (int c = 0; c <= r; c++) {
            
            ans.add((int) val);

            val = val * (r - c) / (c + 1);
        }

        return ans;
    }
}