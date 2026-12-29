class Solution {
    public String minWindow(String s, String t) {
        int n = s.length(), m = t.length();
        if (n < m)
            return "";

        int[] freq = new int[126];

        for (int i = 0; i < m; i++) {
            freq[t.charAt(i)]++;
        }

        int cnt = m, l = 0, minlen = Integer.MAX_VALUE,start=0;

        for (int r = 0; r < n; r++) {
            char c = s.charAt(r);
            if (freq[c] > 0)
                cnt--;
            freq[c]--;

            while(cnt == 0) {
                if (r - l + 1 < minlen) {
                    minlen = r - l + 1;
                    start = l;
                }
                if(freq[s.charAt(l)] >=0) cnt++;
                freq[s.charAt(l)]++;
                l++;
            }

        }
        return minlen == Integer.MAX_VALUE ? "" :s.substring(start,start+minlen);
    }
}