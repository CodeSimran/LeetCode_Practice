class Solution {

    public double maxProbability(
        int n,
        int[][] edges,
        double[] succProb,
        int start_node,
        int end_node
    ) {

        List<List<double[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(new double[]{v, succProb[i]});

            adj.get(v).add(new double[]{u, succProb[i]});
        }

        PriorityQueue<double[]> pq =
            new PriorityQueue<>(
                (a, b) -> Double.compare(b[1], a[1])
            );

        double[] prob = new double[n];

        prob[start_node] = 1.0;

        pq.offer(
            new double[]{
                start_node,
                1.0
            }
        );

        while(!pq.isEmpty()) {
            double[] curr = pq.poll();

            int node = (int) curr[0];
            double currProb = curr[1];

            if(node == end_node) {

                return currProb;
            }

            if(currProb < prob[node]) {

                continue;
            }

            for(double[] nei : adj.get(node)) {
                int next = (int) nei[0];

                double edgeProb = nei[1];

                double newProb =currProb * edgeProb;

                if(newProb > prob[next]) {
                    prob[next] = newProb;

                    pq.offer(
                        new double[]{
                            next,
                            newProb
                        }
                    );
                }
            }
        }

        return 0.0;
    }
}