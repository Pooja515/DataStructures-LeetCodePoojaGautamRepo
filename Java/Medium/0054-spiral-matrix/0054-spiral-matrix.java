class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        if(matrix == null || matrix.length == 0) return ans;
        int n=matrix.length , m=matrix[0].length;

        int left =0,right=m-1 , top=0,bottom = n-1;

        while(top <= bottom && left <= right){
            //explore left to right
            for(int i=left;i <= right ;i++){
                ans.add(matrix[top][i]);
            }
            top++;
            //explore top to bottom
            for(int i=top;i<=bottom;i++){
                   ans.add(matrix[i][right]);
            }
            right--;

            //explore right to left
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                       ans.add(matrix[bottom][i]);
                }
                bottom--;
            }
            //explore bottom to top
            if(left <= right){
                for(int i=bottom ;i >= top;i--){
                       ans.add(matrix[i][left]);
                }
                left++;
            }
        }
        return ans;
    }
}