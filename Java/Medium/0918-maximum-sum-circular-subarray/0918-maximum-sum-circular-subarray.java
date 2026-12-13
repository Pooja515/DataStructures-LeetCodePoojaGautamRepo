class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalsum =0;
        int maxisum =0,minisum =0;
        int maxi= Integer.MIN_VALUE , mini = Integer.MAX_VALUE;

        for(int num : nums){
            totalsum += num;
            maxisum += num;
            minisum += num;

            maxi = Math.max(maxi,maxisum);
            mini = Math.min(mini ,minisum);

            if(maxisum < 0) maxisum =0;
            if(minisum > 0) minisum =0;
        }

        if(maxi < 0) return maxi;
        int circularsum = totalsum - mini;


        return Math.max(maxi,circularsum);
    }
}