class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
       
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        int[] inDeg = new int[numCourses];

        for(int[] edge : prerequisites){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            inDeg[v]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0; i<numCourses; i++){
            if(inDeg[i] == 0){
                queue.offer(i);
            }
        }
        
        List<Set<Integer>> preSet = new ArrayList<>();
        for(int i = 0; i<numCourses; i++){
            preSet.add(new HashSet<>());
        }
        List<Boolean> res = new ArrayList<>();

        while(!queue.isEmpty()){
            int curr = queue.poll();
            for(int neigh : adj.get(curr)){
                preSet.get(neigh).add(curr);
                preSet.get(neigh).addAll(preSet.get(curr));
                inDeg[neigh]--;
                if(inDeg[neigh] == 0){
                    queue.offer(neigh);
                }
            }
        }
       for(int[] query : queries){
        res.add(preSet.get(query[1]).contains(query[0]));
       }

        return res;
    }
}