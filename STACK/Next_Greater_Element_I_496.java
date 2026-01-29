class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // Stack will help us track the "next greater elements" in a monotonic manner.
        Stack<Integer> stack = new Stack<>();
        // Map to store the next greater element for each number in nums2.
        Map<Integer, Integer> map = new HashMap<>();

        // We process nums2 from right to left to find the next greater element for each number.
        for (int i = nums2.length - 1; i >= 0; i--) {
            int curr = nums2[i];

            // Maintain a decreasing stack: 
            // If stack's top is smaller or equal to current element, pop it.
            // This ensures that the top of the stack is always the "next greater element" for the current number.
            while (!stack.isEmpty() && stack.peek() <= curr) {
                stack.pop();
            }

            // If stack is empty, there is no greater element on the right side.
            // Otherwise, the top of the stack is the next greater element.
            int greater = stack.isEmpty() ? -1 : stack.peek();

            // Store the mapping: current element -> next greater element
            map.put(curr, greater);

            // Push the current element to stack for future processing.
            stack.push(curr);
        }

        // Now, build the result array for nums1 using the map we prepared.
        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);  // Lookup the next greater element from the map.
        }

        return ans;
    }
}

