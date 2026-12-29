class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];

        int maxfreq=0 , l=0,maxlen =0;

        for(int r=0;r<s.length();r++){
            char c= s.charAt(r);
            freq[c-'A']++;
            maxfreq = Math.max(maxfreq,freq[c-'A']);

            if(r-l+1 - maxfreq >k){
                char left = s.charAt(l);
                freq[left-'A']--;
                l++;
            }
             maxlen = Math.max(maxlen , r-l+1);

        }

        return maxlen;
    }
}