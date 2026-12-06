class Solution {
    List<Integer> eulerPath = new ArrayList<>();
    
    private void dfs(int node, Map<Integer,List<Integer>> adj) {

        while(adj.containsKey(node) && !adj.get(node).isEmpty()) {
            int next = adj.get(node).remove(adj.get(node).size() - 1);
            dfs(next, adj);
        }

        eulerPath.add(node);
    }
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;

        Map<Integer,List<Integer>> adj = new HashMap<>();

        Map<Integer, Integer> indegree = new HashMap<>();

        Map<Integer, Integer> outdegree = new HashMap<>();

        for(int[] pair: pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);

            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }
        int startNode = pairs[0][0];
        for(int node : adj.keySet()) {
            if(outdegree.getOrDefault(node, 0) - indegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        dfs(startNode, adj);

        Collections.reverse(eulerPath);

        int[][] res = new int[eulerPath.size() - 1][2];

        for(int i = 0; i < eulerPath.size()-1; i++) {
            res[i][0] = eulerPath.get(i);
            res[i][1] = eulerPath.get(i+1);
        }

        return res;
    }
}