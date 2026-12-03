class Solution {
    public int shortestBridge(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int c=0;
         for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    fill(i,j,grid);
                  c=1;
                    break;
                }  }
                if(c==1) break;
           
        }
     int ans=0; 
       ans=  solve(grid);
       return ans;
    }
    private void fill(int i,int j,int[][] grid){
        int n=grid.length;
        int m=grid[0].length;
        if(i<0 || j<0 || i>=n || j>=m || grid[i][j]!=1) return;
        grid[i][j]=2;
        fill(i+1,j,grid);
        fill(i-1,j,grid);
        fill(i,j+1,grid);
        fill(i,j-1,grid);
        
    }
    private int solve(int[][] grid){
        int n=grid.length;
        int ans=101;
       Queue<Dup>q=new LinkedList<>();
       boolean[][] vis=new boolean[n][n];
        for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(grid[i][j]==2){
                vis[i][j]=true;
                q.add(new Dup(i,j));
            }
        }
       }
       int c=0;
       while(!q.isEmpty()){
        int sz=q.size();
        while(sz--!=0){
        Dup k=q.remove();
        int i=k.i;
        int j=k.j;
        if(i+1<n && vis[i+1][j]==false){
        if(grid[i+1][j]==1) return c;
        if(grid[i+1][j]==0) {   
            q.add(new Dup(i+1,j));
            vis[i+1][j]=true;
         }
 }
        if(i-1>=0 && vis[i-1][j]==false){
        if(grid[i-1][j]==1) return c;
          if(grid[i-1][j]==0) {   
             q.add(new Dup(i-1,j));
            vis[i-1][j]=true;
            }
        }
        if(j+1<n && vis[i][j+1]==false){
        if(grid[i][j+1]==1) return c;
           if(grid[i][j+1]==0) { 
              q.add(new Dup(i,j+1));
            vis[i][j+1]=true;
            }
        }
        if(j-1>=0 && vis[i][j-1]==false){
        if(grid[i][j-1]==1) return c;
          if(grid[i][j-1]==0) {
             q.add(new Dup(i,j-1));
            vis[i][j-1]=true;
            }
        }
    
        }
     c++;
        }
    
       return 1;
        }
        class Dup{
            int i, j;
            public Dup(int i,int j){
                this.i=i;
                this.j=j;
               
            }
        }
}