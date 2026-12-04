class Solution {
    List<List<Integer>> res;
    int[] disc;
    int[] low;
    boolean[] vis;
    int timer;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        res = new ArrayList<>();
        disc = new int[n];
        low = new int[n];
        vis = new boolean[n];
        timer = 0;
        
        List<Integer>[] graph = new ArrayList[n];
        for(int i=0;i<n;i++)
            graph[i] = new ArrayList<>();
        
        for(List<Integer> conn : connections) {
            int u = conn.get(0) , v = conn.get(1);
            graph[u].add(v);
            graph[v].add(u);
        }

        dfs(graph,0,-1);
        return res;
    }

    private void dfs(List<Integer>[] graph,int u,int p) {
        vis[u] = true;

        disc[u] = low[u] = timer++;

        for(int v : graph[u]) {
            if(v == p)
                continue;
            
            if(vis[v]) {
                low[u] = Math.min(low[u],disc[v]);
                continue;
            }

            dfs(graph,v,u);
            low[u] = Math.min(low[u],low[v]);

            if(low[v] > disc[u]) {
                res.add(Arrays.asList(u,v));
            }

        }
    }
}