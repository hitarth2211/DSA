class Solution {
    int n;

    private int[] getNSL(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int[] NSL = new int[n];
        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && nums[st.peek()] > nums[i]) st.pop();
            
            if(!st.isEmpty()) NSL[i] = st.peek();
            else NSL[i] = -1;

            st.push(i);
        }

        return NSL;
    }

    private int[] getNSR(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int[] NSR = new int[n];
        for(int i = n-1; i >= 0; i--) {

            while(!st.isEmpty() && nums[st.peek()] >= nums[i]) st.pop();

            if(!st.isEmpty()) NSR[i] = st.peek();
            else NSR[i] = n;
    
            st.push(i);
        }

        return NSR;
    }

    private int[] getNGL(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int[] NGL = new int[n];
        for(int i = 0; i < n; i++) {
            while(!st.isEmpty() && nums[st.peek()] < nums[i]) st.pop();

            if(!st.isEmpty()) NGL[i] = st.peek();
            else NGL[i] = -1;
    
            st.push(i);
        }

        return NGL;
    }

    private int[] getNGR(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int[] NGR = new int[n];
        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]) st.pop();

            if(!st.isEmpty()) NGR[i] = st.peek();
            else NGR[i] = n;
    
            st.push(i);
        }

        return NGR;
    }

    private long maxOfAllSubarray(int[] nums) {
        int[] NGL = getNGL(nums);
        int[] NGR = getNGR(nums);

        long maxSum = 0;
        for(int i = 0; i < n; i++) {
            int left = i - NGL[i];
            int right = NGR[i] - i;

            maxSum += (long)left * right * nums[i];
        }
        
        return maxSum;
    }

    private long minOfAllSubarray(int[] nums) {
        int[] NSL = getNSL(nums);
        int[] NSR = getNSR(nums);

        long minSum = 0;
        for(int i = 0; i < n; i++) {
            int left = i - NSL[i];
            int right = NSR[i] - i;

            minSum += (long)left * right * nums[i];
        }

        return minSum;
    }

    public long subArrayRanges(int[] nums) {
        n = nums.length;

        return maxOfAllSubarray(nums) - minOfAllSubarray(nums);
    }
}