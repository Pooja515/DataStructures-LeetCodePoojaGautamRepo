class Solution {
    
    int[][] memo;
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for(int num : nums){
           sum += num;
        } 

        if(sum % 2 != 0) return false;

        int target = sum/2;

        memo = new int[n][target+1];
        for(int[] row : memo){
            Arrays.fill(row,-1);
        }

        return f(n-1,target ,nums);
        
    }

    boolean f(int i ,int target ,int[] nums){
        if(i==0){
            return nums[i] == target;
        }

        if(memo[i][target] != -1) return memo[i][target] == 1;

        boolean nottake = f(i-1,target,nums);
        boolean take = false;
        if(nums[i] <= target) {
            take = f(i-1,target-nums[i],nums);
        }

         memo[i][target]= (take || nottake) ? 1:0;

         return take || nottake;
    }
}