class Solution {
    static class Pair {
        int node;
        long distance;

        Pair(int node, long distance) {
            this.node = node;
            this.distance = distance;
        }
    }

    public int countPaths(int n, int[][] roads) {

        long MOD = 1000000007;

        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int wt = road[2];

            adj.get(u).add(new Pair(v, wt));
            adj.get(v).add(new Pair(u, wt));
        }

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        long[] ways = new long[n];

        PriorityQueue<Pair> pq =
            new PriorityQueue<>((a, b) ->
                Long.compare(a.distance, b.distance));

        dist[0] = 0;
        ways[0] = 1;

        pq.offer(new Pair(0, 0));

        while (!pq.isEmpty()) {

            Pair current = pq.poll();

            int node = current.node;
            long distance = current.distance;

            if (distance > dist[node]) {
                continue;
            }

            for (Pair next : adj.get(node)) {

                int nextNode = next.node;
                long newDistance = distance + next.distance;

                if (newDistance < dist[nextNode]) {

                    dist[nextNode] = newDistance;
                    ways[nextNode] = ways[node];

                    pq.offer(new Pair(nextNode, newDistance));
                }

                else if (newDistance == dist[nextNode]) {

                    ways[nextNode] =
                        (ways[nextNode] + ways[node]) % MOD;
                }
            }
        }

        return (int) ways[n - 1];
    }
}