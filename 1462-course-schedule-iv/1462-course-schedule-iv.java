class Solution {
    public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int[] i: prerequisites){
            if(!map.containsKey(i[0])){
                map.put(i[0], new ArrayList<>());
            }
            map.get(i[0]).add(i[1]);
        }
        List<Boolean> ans= new ArrayList<>();
        for(int[] i: queries){
            ans.add(check(i[0], i[1], n, map));
        }
        return ans;
    }
    public boolean check(int i, int j, int n, Map<Integer, List<Integer>> map){
        Queue<Integer> q= new LinkedList<>();
        q.add(i);
        boolean[] visited= new boolean[n];
        visited[i]= true;
        while(!q.isEmpty()){
            int u= q.poll();
            if(u==j) return true;
            if(!map.containsKey(u)) continue;
            for(int k: map.get(u)){
                if(!visited[k]) q.add(k);
                visited[k]=true;
            }
        }
        return false;
    }
}