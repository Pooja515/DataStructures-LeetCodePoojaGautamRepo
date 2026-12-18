class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Deque<Integer> stack = new ArrayDeque<>();
        Map<Integer, Integer> map = new HashMap<>();

        // Find next greater elements in nums2
        for (int num : nums2) {

            while (!stack.isEmpty() &&
                   num > stack.peek()) {

                int smaller = stack.pop();
                map.put(smaller, num);
            }

            stack.push(num);
        }

        // Build answer for nums1
        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {

            ans[i] = map.getOrDefault(nums1[i], -1);
        }

        return ans;
    }
}