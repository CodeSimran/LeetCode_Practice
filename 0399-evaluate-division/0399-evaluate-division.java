class Solution {
    class Triple {
        String u;
        String v;
        double w;

        public Triple(String u, String v, double w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    public double[] calcEquation(
        List<List<String>> equations, 
        double[] values, 
        List<List<String>> queries
        ) {

        HashMap<String, List<Triple>> adjList = new HashMap(); 
        
        for (int i = 0 ; i < equations.size(); i++) {
            List<String> equation = equations.get(i);
            double value = values[i];
            String u = equation.get(0);
            String v = equation.get(1);
            Triple uTriple = new Triple(u, v, value);
            Triple vTriple = new Triple(v, u, 1 / value);

            adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(uTriple);
            adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(vTriple);
        }

        double[] ans = new double[queries.size()];

        for (int i = 0 ; i < queries.size(); i++) {
            List<String> query = queries.get(i);
            String u = query.get(0);
            String v = query.get(1);
            
            if (!adjList.containsKey(u) || !adjList.containsKey(v)) {
                ans[i] = -1.0;
            } else if (u.equals(v)) {
                ans[i] = 1.0;
            } else {
                HashSet<String> visited = new HashSet<>();
                ans[i] = dfs(u, v, adjList, visited);
            }
        }

        return ans;
    }

    private double dfs(String current, String target, HashMap<String, List<Triple>> adjList, HashSet<String> visited) {
        if (current.equals(target)) {
            return 1.0;
        }
        
        visited.add(current);
        
        for (Triple neighbor : adjList.get(current)) {
            if (!visited.contains(neighbor.v)) {
                double result = dfs(neighbor.v, target, adjList, visited);
                
                if (result != -1.0) {
                    return neighbor.w * result;
                }
            }
        }
        
        return -1.0;
    }
}