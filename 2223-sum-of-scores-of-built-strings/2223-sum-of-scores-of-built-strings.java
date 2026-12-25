class Solution {

    public long sumScores(String s) {
        int n = s.length();
        long res = n;
        int[] lps = computeLPSArray(s);
        //System.out.println(Arrays.toString(lps));
        int[] dp = new int[n];
        for (int i = 1; i < n; i++) {
            dp[i] = lps[i] == 0 ? 0: dp[lps[i] - 1] + 1;
            res += dp[i];
        }
        //System.out.println(Arrays.toString(dp));
        return res;
    }

    // look KMP algorithm for text searching
    private int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0)
                    len = lps[len - 1];
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}