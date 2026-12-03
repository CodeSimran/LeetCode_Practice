class Solution {
    class Disjoint
    {
        int parent[];
        int size[];
        Disjoint(int n)
        {
            parent = new int[n];
            size = new int[n];
            for(int i=0;i<n;i++)
            {
                parent[i]=i;
                size[i]=1;
            }
        }
        int findUltimateParent(int node)
        {
            if(parent[node]==node)return node;
            return parent[node]=findUltimateParent(parent[node]);
        }
        void unionBySize(int u,int v)
        {
            int pu = findUltimateParent(u);
            int pv = findUltimateParent(v);

            if(pu==pv)return;
            if(size[pu]<size[pv])
            {
                parent[pu]=pv;
                size[pv]+=size[pu];
            }
            else
            {
                parent[pv]=pu;
                size[pu]+=size[pv];
            }
        }
    }
    public int removeStones(int[][] stones) {
        int n = stones.length;
        Disjoint ds = new Disjoint(20002);
        Set<Integer> used = new HashSet<>();
        for(int arr[] : stones)
        {
            int row = arr[0];
            int col = arr[1]+10001;

            ds.unionBySize(row,col);
            used.add(row);
            used.add(col);
        }
        Set<Integer> components = new HashSet<>();
        for(int node : used)
        {
            components.add(ds.findUltimateParent(node));
        }
        return n-components.size();
    }
}