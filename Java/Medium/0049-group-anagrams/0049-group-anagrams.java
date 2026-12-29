class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //List<List<String>> ans = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            int[] freq = new int[26];
            for (char c : str.toCharArray()) {
                freq[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();

            for (int num : freq) {
                sb.append(num);
                sb.append('#');
            }

            String key = new String(sb.toString());

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);

        }
        return new ArrayList<>(map.values());
    }
}