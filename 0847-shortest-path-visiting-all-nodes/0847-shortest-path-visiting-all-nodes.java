/*
Intuition:
----------
- We need the shortest walk that visits every node.
- Since revisiting nodes/edges is allowed, this is NOT an MST problem.
- The important observation is that our state is determined by:
    1. Current node.
    2. Set of nodes visited so far.

- We represent the visited set using a bitmask.
  Example:
      n = 4
      mask = 1011
      => nodes {0,1,3} have been visited.

- Two states having the same mask are NOT necessarily equivalent.
  Example:
      (node = 0, mask = 0111)
      (node = 2, mask = 0111)

  These are different because future distances depend on the current node.
  Therefore, visited[node][mask] is required instead of visited[mask].

Approach:
---------
- Start a BFS simultaneously from every node (Multi-source BFS).
- Initial states:
      (0, 0001)
      (1, 0010)
      (2, 0100)
      ...
- During BFS, move to every neighbor and update the visited mask.
- As soon as a state reaches the mask where every bit is set,
  we have visited every node and can immediately return the distance.
- Since every edge has weight 1, BFS guarantees that the first time we
  reach the final mask is the minimum possible path length.

Time Complexity:
----------------
There are at most:
    n * 2^n
states.

For each state we iterate over its neighbors.

Time:  O((n + E) * 2^n)
Space: O(n * 2^n)
*/

class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;

        int ans = Integer.MAX_VALUE;
        int fmask = (1 << n) - 1;
        
        boolean dp[][] = new boolean[n][fmask+1];

        Queue<int []> q = new PriorityQueue<>((a,b)->a[1]-b[1]);

        for(int start=0;start<n;start++){
            q.offer(new int[]{start,0,1 << start});
            dp[start][1 << start] = true;
        }

        while(true){
            int arr[] = q.poll();
            int p = arr[0] , d = arr[1] , m = arr[2];

            if(m == fmask)
                return d;

            for(int c : graph[p]){
                int nM = m | (1 << c);
                if(!dp[c][nM]){
                    q.offer(new int[]{c,d+1,nM});
                    dp[c][nM] = true;
                }
            }
        }
    }
}