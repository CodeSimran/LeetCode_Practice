class Solution {
    void dfs(List<List<Integer>> adj, int city, boolean[] visited) {
        visited[city] = true;

        for (int neighbour : adj.get(city))
            if (!visited[neighbour])
                dfs(adj, neighbour, visited);
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        List<List<Integer>> adj = new ArrayList<>();

        for (int u = 0; u < n; u++) {
            adj.add(new ArrayList<>());
            for (int v = 0; v < n; v++) 
                if (u != v && isConnected[u][v] == 1) 
                    adj.get(u).add(v);
        }

        int result = 0;
        boolean[] visited = new boolean[n];

        for (int city = 0; city < n; city++) {
            if (!visited[city]) {
                dfs(adj, city, visited);
                result++;
            }
        }

        return result;
    }
}