class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int jobs[][] = new int[startTime.length][3];
        int n = startTime.length;

        for(int i=0; i<startTime.length; i++){
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];

        }

        Arrays.sort(jobs, Comparator.comparingDouble(o -> o[1]));
        
        int [] dp = new int[n];
        dp[0] = jobs[0][2];

        for(int i=1; i<n; i++){
            int skip = dp[i-1];
            int take = jobs[i][2];

            for(int j=i-1; j>=0; j--){
                if(jobs[j][1] <= jobs[i][0]){
                    take += dp[j];
                    break;
                }   
            }
            dp[i] = Math.max(skip , take);
        }
        return dp[n-1];
    }
}