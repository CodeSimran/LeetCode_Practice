class Solution {
  // T0..T37, so the array needs 38 entries
  private static final int[] dp = new int[38];

  // Runs once when the class is loaded
  static {
    // Base cases
    dp[0] = 0;
    dp[1] = dp[2] = 1;

    // Fill the remaining entries from the recurrence
    for (int i = 3; i < 38; i++) {
      dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
    }
  }

  public int tribonacci(int n) {
    return dp[n];
  }
}