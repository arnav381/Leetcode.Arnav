class Solution {
    long[] dp;

    long fun (int i, int[][] questions){

        if (i >= questions.length){
            return 0;
        }

        if (dp[i] != -1){
            return dp[i];
        }

        long take = questions[i][0] + fun (i + questions[i][1] + 1, questions);
        long skip = fun (i + 1, questions);

        return dp[i] = Math.max(take, skip);
    }

    public long mostPoints(int[][] questions) {

        dp = new long[questions.length];
        Arrays.fill(dp, -1);

        return fun (0,questions);
    }
}