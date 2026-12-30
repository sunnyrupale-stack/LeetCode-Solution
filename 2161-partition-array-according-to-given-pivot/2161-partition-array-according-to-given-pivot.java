class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        List<Integer> first = new ArrayList<>();
        List<Integer> last = new ArrayList<>();
        int pf = 0; // pivot frequencies

        for(int i = 0; i < nums.length; i++){
            if(nums[i] < pivot) first.add(nums[i]);
            else if(nums[i] > pivot) last.add(nums[i]);
            else pf++;
        }

        int idx = 0;
        for(int i = 0; i < first.size(); i++){
            nums[idx++] = first.get(i);
        }

        while(pf != 0){
            nums[idx++] = pivot;
            pf--; 
        }

        for(int i = 0; i < last.size(); i++){
            nums[idx++] = last.get(i);
        }
        return nums;
    }
    private void swap(int[] nums,int f,int s){
        int t = nums[f];
        nums[f] = nums[s];
        nums[s] = t;
    }

    private void reverse(int[] nums,int f,int l){
        while(f < l){
            swap(nums,f,l);
            f++;
            l--;
        }
    }
}