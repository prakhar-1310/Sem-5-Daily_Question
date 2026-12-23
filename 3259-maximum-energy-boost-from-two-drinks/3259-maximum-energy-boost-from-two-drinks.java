class Solution {
    public long maxEnergyBoost(int[] energyDrinkA, int[] energyDrinkB) {
        int n = energyDrinkA.length;
        long dp[][] = new long[n][2];
        for(long i[] : dp){
            Arrays.fill(i, -1);
        }
        long opt1 = helper(0, energyDrinkA, energyDrinkB, 0, dp);
        for(long i[] : dp){
            Arrays.fill(i, -1);
        }
        long opt2 = helper(0, energyDrinkB, energyDrinkA, 1, dp);

        return Math.max(opt1, opt2);
    }

    public long helper(int i, int dA[], int dB[], int state, long dp[][]){
        if(i>=dA.length){
            return 0;
        }

        if(dp[i][state]!=-1){
            return dp[i][state];
        }

        // opt1
        long opt1 = dA[i]+helper(i+1, dA, dB, state, dp);

        // opt2 -> Drink and switch
        long opt2 = dA[i]+helper(i+2, dB, dA, (state+1)%2, dp);

        return dp[i][state] = Math.max(opt1, opt2);
    }
}