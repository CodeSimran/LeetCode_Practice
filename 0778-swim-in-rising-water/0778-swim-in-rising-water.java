class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int dir[][] = {{-1,0},{1,0},{0,1},{0,-1}};
        int lo=grid[0][0],hi=0;
        for(int i=0;i<n;i++)
           for(int j=0;j<n;j++)
              hi=Math.max(hi,grid[i][j]);

        while(lo<hi)
        {
            int mid = (hi+lo)/2;
            if(possible(grid,n,mid,dir))hi=mid;
            else lo=mid+1;
        }
        return lo;
    }
    boolean possible(int grid[][],int n,int mid,int dir[][])
    {
        if(grid[0][0]>mid)return false;
        boolean vis[][]=new boolean[n][n];
        return dfs(grid,0,0,n,mid,dir,vis); 
    }
    boolean dfs(int grid[][],int r,int c,int n,int mid,int dir[][],boolean vis[][])
    {
        if(r==n-1 && c==n-1)return true;
        vis[r][c]=true;

        for(int d[]:dir)
        {
            int nr = r+d[0];
            int nc = c+d[1];
            if(nr>=0 && nr<n && nc>=0 && nc<n && !vis[nr][nc])
            {
                if(grid[nr][nc]<=mid)
                {
                    if(dfs(grid,nr,nc,n,mid,dir,vis))return true;
                }
            }
        }
        return false;
    }
}