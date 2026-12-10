class Solution {
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[][] dp = new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return solve(0,0,word1, word2, n, m, dp);
    }

    public int solve(int i, int j, String word1, String word2, int n, int m, int[][] dp){
        if(i == n) return m-j;
        if(j == m) return n-i;
        if(dp[i][j]!=-1) return dp[i][j];

        if(word1.charAt(i) == word2.charAt(j)){
            return dp[i][j] = solve(i+1,j+1,word1,word2,n,m,dp);
        }

        int res = Math.min(solve(i+1,j,word1,word2,n,m,dp), 
        Math.min(solve(i,j+1,word1,word2,n,m,dp), solve(i+1,j+1,word1,word2,n,m,dp)));

        return dp[i][j] = res+1;
    }
}
