class Solution {
    public int maxSubArray(int[] nums) {
        int maxi = Integer.MIN_VALUE,sum=0;
        for(int r=0;r<nums.length;r++){
             sum += nums[r];
             maxi = Math.max(maxi,sum);

             if(sum < 0) sum =0;
        }
        return maxi;
    }
}