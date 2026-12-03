class Solution {
static int find(int a,int par[]){
    if(par[a]==-1){
        return a;
    }
    int ans = find(par[a],par);
    par[a] = ans;
    return ans;
}
boolean unite_(int a,int b,int par[],int rank[]){
    a = find(a,par);
    b= find(b,par);
    if(a==b){
        return false;
    }
    if(rank[a]>rank[b]){
        par[b]=a;
    }else if(rank[b]>rank[a]){
        par[a]=b;
    }//both have same rank
    else{
        par[b] = a;
        rank[a]++;
    }
    return true;
}
    public int makeConnected(int n, int[][] connections) {
        int par[]=new int[n];
        int rank[]=new int[n];

        for(int i=0;i<n;i++){
            par[i]=-1;
            rank[i]= 1;
        }
        for(int i=0;i<connections.length;i++){
            int u = connections[i][0];
            int v = connections[i][1];
            unite_(u,v,par,rank);
          
        }
        int cnt =0;
        for(int i=0;i<n;i++){
            if(par[i]==-1)cnt++;
        }
        int edges = connections.length;
        if(edges<(n-1))return -1;
        return cnt-1;
    }
}