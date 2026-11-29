class Solution {
    public int[] rearrangeArray(int[] nums) {
        int j = 0,n = nums.length,k = n/2;
        int[] ans = new int[n];
    
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                ans[j++] = nums[i];
            }
        }
        
        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                ans[j++] = nums[i];
            }
        }

        j = 0;
        for (int i = 0; i < n ; i++) {
            if (i % 2 == 0) {
                nums[i] = ans[j++];
            } else {
                nums[i] = ans[k++];
            }
        }
        return nums;
    }
}