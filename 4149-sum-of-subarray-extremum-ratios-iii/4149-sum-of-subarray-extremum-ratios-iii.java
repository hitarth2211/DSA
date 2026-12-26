class Solution {
    public long extremumRatioSum(int[] nums) {
        long res = 0;
        int n = nums.length;
        int i = 0;
        while(i < n) {
            int j = i;
            int ele = nums[i];
            long count = 0;
            while(j < n && nums[j] == ele) {
                count++;
                j++;
            }

            long subarrays = (count) * (count + 1) / 2;

            res += subarrays;
            
            i += count;
        }
        return res;
    }
}