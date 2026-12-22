class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Deque<Integer> st = new ArrayDeque<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] ans = new int[nums1.length];

        for(int num : nums2){
            while(!st.isEmpty() && st.peek() < num){
                int remove =st.pop();
                map.put(remove,num);
            }
            st.push(num);
        }

        for(int i=0;i<nums1.length;i++){
            ans[i] = map.getOrDefault(nums1[i] ,-1);
        }

        return ans;
    }
}