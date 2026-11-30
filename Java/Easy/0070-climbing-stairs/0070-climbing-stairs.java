class Solution {
    int[] memo;
    public int climbStairs(int n) {
           if(n == 1 || n==2) return n;

           memo = new int[n+1];
           Arrays.fill(memo,-1);

           return climb(n);
    }

    int climb(int i){
           if(i == 1 || i==2) return i;

           if(memo[i] != -1) return memo[i];
           
           return memo[i] =  climb(i-1) + climb(i-2);   
    }
}