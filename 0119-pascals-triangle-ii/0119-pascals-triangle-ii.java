class Solution {
    public List<Integer> getRow(int r) {
        List<Integer> row = new ArrayList<>();
        long val = 1;

        for(int c = 0; c <= r; c++){
            row.add((int)val);

            val = val * (r-c) / (c+1);
        }
        return row;
    }
}