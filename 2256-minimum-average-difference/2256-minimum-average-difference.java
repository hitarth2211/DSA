class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long currSum = 0;
        for(int x : nums) sum += x;

        long min = Long.MAX_VALUE;
        int idx = 0;
        for(int i = 0; i < n; i++) {
            currSum += nums[i];
            long rightSum = sum - currSum;
            int ele = i+1;
            int rightEle = n - i - 1 ;
            long avg = currSum / ele;
            long rightAvg = rightSum / ((rightEle == 0) ? 1 : rightEle);

            if(Math.abs(avg - rightAvg) < min) {
                idx = i;
                min = Math.abs(avg - rightAvg);
            }
        }
        
        return idx; 
    }
}