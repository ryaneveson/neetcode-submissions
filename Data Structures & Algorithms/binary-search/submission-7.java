class Solution {
    public int search(int[] nums, int target) {
        int r = nums.length-1;
        int l = 0;
        while(l<=r){
            int med = l+(r-l)/2;
            if(target == nums[med]){
                return med;
            }else if(target< nums[med]){
                r = med-1;
            }else if(target> nums[med]){
                l = med+1;
            }
        }
        return -1;
    }
}
