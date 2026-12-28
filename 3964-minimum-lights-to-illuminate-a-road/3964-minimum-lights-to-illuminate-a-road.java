class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diffArray = new int[n];
        
        for(int i = 0; i < n; i++) {
            int v = lights[i];
            if(v == 0) continue;
            int startIdx = Math.max(0, i-v);
            int endIdx = Math.min(n-1, i+v);

            diffArray[startIdx]++;
            if(endIdx + 1 < n) diffArray[endIdx + 1]--;
        }

        for(int i = 1; i < n; i++) {
            diffArray[i] = diffArray[i-1] + diffArray[i];
        }

        int res = 0, i = 0;
        while(i < n) {
            if(diffArray[i] == 0) {
                res++;
                i += 3;
            }
            else i++;
        }
        
        return res;
    }
}