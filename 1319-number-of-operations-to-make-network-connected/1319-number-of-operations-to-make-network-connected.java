class Solution {

    int[] parent;
    int find(int node){

        if(parent[node]==-1){
            parent[node] = node;
            return node;
        }
        else if(parent[node] == node){
            return node;
        }

        return parent[node] = find(parent[node]);
    }

    void connect(int from , int to){
        parent[to] = from;
    }
    public int makeConnected(int n, int[][] connections) {
        //just getting the count of connected components is fine
        parent = new int[n];
        int count = 0;
        Arrays.fill(parent, -1);
        for(int[] conn: connections){

            int from = find(conn[0]);

            int to = find(conn[1]);

            if(from != to){
                connect(from , to);
                n--;
            }else{
                count++;
            }
        }

        if(count >= n-1){
            return n-1;
        }else{
            return -1;
        }
        
    }
}