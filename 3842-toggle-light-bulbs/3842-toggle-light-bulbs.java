class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] status = new int[101];
        List<Integer> res = new ArrayList<>();
        int n = bulbs.size();
        // Arrays.fill(status, -1);

        for(int i = 0; i < n; i++) {
            int idx = bulbs.get(i);
            status[idx] = (status[idx] == 1) ? 0 : 1;
        }

        for(int i = 0 ; i <= 100; i++) {
            if(status[i] == 1) res.add(i);
        } 

        return res;
    }
}