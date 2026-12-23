class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        long ans=Long.MIN_VALUE;

        long dp[][][] = new long[events.length][events.length+1][3];
        for(long i[][] : dp){
            for(long j[] : i){
                Arrays.fill(j, -1);
            }
        }

        for(int s=0;s<3;s++){
            ans = Math.max(ans, events[0][s] + helper(1, 1, decay, events, transitionCost, s, dp));
        }

        return ans;

    }

    public long helper(int i, int k, int dec[], int events[][], int tc[][], int prevS, long dp[][][]){
        if(i>=events.length){
            return 0;
        }

        if(dp[i][k][prevS]!=-1)return dp[i][k][prevS];

        // opt1 same state
        long opt1 = events[i][prevS] - 1L*dec[prevS]*k + helper(i+1, k+1, dec, events, tc, prevS, dp);

        // opt2 change the state
        long opt2=Long.MIN_VALUE;

        for(int s=0;s<3;s++){
            if(s==prevS)continue;

            opt2 = Math.max(opt2, events[i][s] - tc[prevS][s] + helper(i+1, 1, dec, events, tc, s, dp));
        }

        return dp[i][k][prevS]=Math.max(opt1, opt2);

    }
}