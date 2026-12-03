// Input: n = 3, edges = [[0,1],[1,2],[0,2]], succProb = [0.5,0.5,0.2], start = 0, end = 2
// Output: 0.25000
// Explanation: There are two paths from start to end, one having a probability of success = 0.2 and the other has 0.5 * 0.5 = 0.25.

class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<double[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        int index = 0;

        for (int[] edge : edges) {
            int src = edge[0];
            int dest = edge[1];
            double wt = succProb[index];
            index++;

            adj.get(src).add(new double[] { dest, wt });
            adj.get(dest).add(new double[] { src, wt });
        }

        double[] prob = new double[n];

        prob[start_node] = 1.0;

        PriorityQueue<double[]> queue = new PriorityQueue<>(
                (a, b) -> Double.compare(b[0], a[0]));

        queue.offer(new double[] { 1.0, start_node });

        while (!queue.isEmpty()) {
            double[] curr = queue.poll();

            double currProb = curr[0];
            int node = (int) curr[1];

            if (currProb < prob[node]) {
                continue;
            }

            if (node == end_node) {
                return currProb;
            }

            for (double[] neigh : adj.get(node)) {
                int newNode = (int) neigh[0];
                double wt = neigh[1];

                double newWt = currProb * wt;

                if (newWt > prob[newNode]) {
                    prob[newNode] = newWt;
                    queue.offer(new double[] { newWt, newNode });
                }

            }

        }

        return 0.0;

    }
}