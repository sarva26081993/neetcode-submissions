class Solution {
    public int[] countBits(int n) {
        int count = 0;
        int dp[] = new int[n+1];

        dp[0] = 0;

        for(int i = 1 ; i <= n ; i++){
            dp[i] = dp[i/2] + (i%2);
        }

        return dp;
        
    }
}
