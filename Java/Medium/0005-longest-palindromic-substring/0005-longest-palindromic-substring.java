class Solution {
    int maxi=0,start=0;
    public String longestPalindrome(String s) {
        
        for(int i=0;i<s.length();i++){
            expand(i,i,s);
            expand(i,i+1,s);
        }

        return s.substring(start,start + maxi);
    }

    void expand(int l,int r,String s){
        while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
         
            l--;r++;
        }
        if(r-l-1 > maxi){
            maxi=r-l-1;
            start =l+1;
        }
    }
}