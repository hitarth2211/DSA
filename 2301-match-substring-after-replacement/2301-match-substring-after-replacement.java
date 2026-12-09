class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();
        if(n > m) return false;

        HashMap<Character, Set<Character>> map = new HashMap<>();

        for(char[] mapping : mappings) {
            char from = mapping[0];
            char to = mapping[1];

            map.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        } 

        for(int i = 0; i <= m-n; i++) {
            boolean found = true;
            for(int j = 0; j < n; j++) {
                char c1 = sub.charAt(j);
                char c2 = s.charAt(i+j); 

                if(c1 != c2 &&(map.get(c1) == null || !map.get(c1).contains(c2))) {
                    found = false;
                    break;
                }
            }
            if(found) return true;
        }
        
        return false;
    }
}