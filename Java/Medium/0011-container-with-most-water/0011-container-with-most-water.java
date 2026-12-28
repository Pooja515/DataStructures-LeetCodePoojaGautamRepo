class Solution {
    public int maxArea(int[] height) {
        int l=0,r = height.length-1;
        int maxi=0;

        while(l <= r){
          int length= Math.min(height[l],height[r]);
          int b = r-l;
          int area = length*b;
          maxi = Math.max(maxi, area);

          if(height[l] <= height[r]) l++;
          else{
            r--;
          }
        }
        return maxi;
    }
}