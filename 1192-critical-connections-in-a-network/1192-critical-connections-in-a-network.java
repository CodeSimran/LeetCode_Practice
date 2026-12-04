class Solution {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int tin[]=new int[n];
        int low[]=new int[n];
        boolean visited[]=new boolean[n];
        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
           graph.add(new ArrayList<>()); 
        }
        for(int i=0;i<connections.size();i++)
        {
            graph.get(connections.get(i).get(0)).add(connections.get(i).get(1));
             graph.get(connections.get(i).get(1)).add(connections.get(i).get(0));
        }
        List<List<Integer>> ans=new ArrayList<>();
        tin[0]=0;
        low[0]=0;
        dfs(ans,graph,visited,0,1,tin,low);
        return ans;

    }
    public void dfs(List<List<Integer>> ans,List<List<Integer>> graph,boolean visited[],int node,int timer,int tin[],int low[])
    {
        visited[node]=true;
       
        for(int x:graph.get(node))
        {
            if(!visited[x])
            {
                tin[x]=timer;
                low[x]=timer;
                dfs(ans,graph,visited,x,timer+1,tin,low);
                 for(int y:graph.get(x))
                {
                    if(low[x]>low[y] && y!=node)
                    {
                        low[x]=low[y];
                    }
                    
                }
                if(tin[node]<low[x])
                {
                    List<Integer> w=new ArrayList<>();
                    w.add(node);
                    w.add(x);
                    ans.add(w);
                }
                

            }
            else
            {
                if(low[x]>low[node])
                {
                   low[x]=low[node];
                }
            }
        }
    }
}