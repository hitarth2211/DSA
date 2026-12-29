class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        Map<Character, List<Integer>> sIndices = new HashMap<>();
        Map<Character, List<Integer>> tIndices = new HashMap<>();

        for(int i = 0; i < n; i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            
            sIndices.putIfAbsent(ch1, new ArrayList<>());
            tIndices.putIfAbsent(ch2, new ArrayList<>());
            
            sIndices.get(ch1).add(i);
            tIndices.get(ch2).add(i);
        }

        Map<Character, Integer> sPtr = new HashMap<>();
        Map<Character, Integer> tPtr = new HashMap<>();
        long res = 0;
        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            int p = sIndices.get(ch).get(sPtr.getOrDefault(ch, 0));
            int q = tIndices.get(ch).get(tPtr.getOrDefault(ch, 0));

            res += Math.abs(p - q);

            sPtr.put(ch, sPtr.getOrDefault(ch, 0) + 1);
            tPtr.put(ch, tPtr.getOrDefault(ch, 0) + 1);
        }

        return res;
    }
}