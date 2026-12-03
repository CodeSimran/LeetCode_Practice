class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        Queue<Integer> q = new LinkedList<>();

        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(mat[i][j]==0) {
                    q.add(i);
                    q.add(j);
                } else {
                    mat[i][j]=-1;
                }
            }
        }
        int[] ni = {1,0,-1,0};
        int[] nj = {0,1,0,-1};

        while(!q.isEmpty()) {
            int r = q.remove();
            int c = q.remove();
            for(int k=0; k<4; k++) {
                int nrow = r+ni[k];
                int ncol = c+nj[k];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && mat[nrow][ncol]==-1) {
                    mat[nrow][ncol]=mat[r][c]+1;
                    q.add(nrow);
                    q.add(ncol);
                }
            }
        }
        return mat;
    }
}