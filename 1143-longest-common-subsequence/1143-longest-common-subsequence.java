class Solution {
    public int fun(String text1, String text2, int size1, int size2, 
    int dp[][], int i, int j)
    {
        if(i == size1 || j == size2)
        return 0;
        if(dp[i][j] != -1)
        return dp[i][j];
        if(text1.charAt(i) == text2.charAt(j))
        return dp[i][j] = 1 + fun(text1, text2, size1, size2, dp, i+1, j+1);
        else
        {
            int c1 = fun(text1, text2, size1, size2, dp, i+1, j);
            int c2 = fun(text1, text2, size1, size2, dp, i, j+1);
            dp[i][j] = Math.max(c1, c2);
            return dp[i][j];
        }    
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int size1 = text1.length();
        int size2 = text2.length();
        int [][]dp = new int[size1+1][size2+1];
        int i = 0, j = 0;
        for(int[] row : dp)
            Arrays.fill( row, -1);
        return fun(text1, text2, size1, size2, dp, i, j);
    
    }
}