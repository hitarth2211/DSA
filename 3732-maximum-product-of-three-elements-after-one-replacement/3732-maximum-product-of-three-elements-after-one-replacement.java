class Solution {
    public long maxProduct(int[] nums) {
        long first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        int n = nums.length;
        
        for(int i = 0; i < n; i++) {
            if(Math.abs(nums[i]) > first) {
                second = first;
                first = Math.abs(nums[i]);
            }
            else if(second < Math.abs(nums[i])) {
                second = Math.abs(nums[i]);
            }
        }
        
        return first * second * (100000);
    }
}