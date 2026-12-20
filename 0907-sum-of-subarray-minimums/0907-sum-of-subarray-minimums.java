    class Solution {
        int mod = 1_000_000_007;
        int n;

        private int[] getNSL(int[] nums) {
            int[] NSL = new int[n];
            Stack<Integer> st = new Stack<>();

            for(int i = 0; i < n; i++) {
                while(!st.isEmpty() && nums[st.peek()] > nums[i]) st.pop();

                NSL[i] = st.isEmpty() ? -1 : st.peek();

                st.push(i);
            }
            return NSL;
        }

        private int[] getNSR(int[] nums) {
            int[] NSR = new int[n];
            Stack<Integer> st = new Stack<>();

            for(int i = n-1; i >= 0; i--) {
                while(!st.isEmpty() && nums[st.peek()] >= nums[i]) st.pop();

                NSR[i] = st.isEmpty() ? n : st.peek();

                st.push(i);
            }
            return NSR;
        }

        private long minOfAllSubarray(int[] nums) {
            int[] NSL = getNSL(nums);
            int[] NSR = getNSR(nums);

            long minSum = 0;
            for(int i = 0; i < n; i++) {
                int left = i - NSL[i];
                int right = NSR[i] - i;

                minSum = ((minSum + ((long)left * right) % mod * nums[i]) % mod) % mod;
            } 
            return minSum;
        }

        public int sumSubarrayMins(int[] arr) {
            n = arr.length;

            return (int)minOfAllSubarray(arr) % mod;
        }
    }