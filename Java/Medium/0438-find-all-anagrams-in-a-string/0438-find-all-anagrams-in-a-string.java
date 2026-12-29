class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int n = s.length() , m=p.length();

        if(n<m) return ans;

        int[] freq=new int[26];

        for(int i=0;i<m;i++){
            char c= p.charAt(i);
            freq[c-'a']++;
        }

        int l=0,cnt=m;

        for(int r=0;r<n;r++){

            char c = s.charAt(r);
            if(freq[c-'a'] > 0) cnt--;
            freq[c-'a']--;

           while(r-l+1 == m){
            if(cnt==0){
                ans.add(l);
            }

            char left = s.charAt(l);
            if(freq[left-'a'] >=0) cnt++;
            freq[left-'a']++;
            l++;
           }
        }

        return ans;
    }
}