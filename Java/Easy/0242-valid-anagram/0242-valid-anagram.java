class Solution {
    public boolean isAnagram(String s, String t) {

       // if(s.length()==null || t.length()==null) return false;
        int n = s.length() , m = t.length();
       
        if(m<n || n<m) return false;

        int[] freq = new int[26];

        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        int cnt=n;
         for(int i=0;i<m;i++){
            if(freq[t.charAt(i)-'a'] > 0) cnt--;
            freq[t.charAt(i)-'a']--;

            if(cnt==0) return true;
            if(freq[t.charAt(i)-'a']<0) return false;
        }

        return true;

    }
}