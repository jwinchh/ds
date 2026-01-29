import java.util.*;

class Solution {

    // Main function: Maximum in each sliding window
    public int[] maxSlidingWindow(int[] nums, int k) {
        int index = 0;
        int n = nums.length;

        // Deque will store indices of elements in the current window
        // The front of the deque always has the index of the max element in the window
        Deque<Integer> deque = new LinkedList<>();

        // Result array to store max of each sliding window
        int[] ans = new int[n - k + 1];

        // Loop through all elements of the array
        for (int i = 0; i < n; i++) {

            // Remove indices that are out of the current window
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.removeFirst();
            }

            // Remove smaller values from the back
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.removeLast();
            }

            // Add current index to the back of deque
            deque.addLast(i);

            // Once we reach window size, take max from front
            if (i >= k - 1) {
                ans[index++] = nums[deque.peekFirst()];
            }
        }

        return ans;
    }

    // ================================
    // 🧪 Examples of Deque operations:
    // ================================

    public void demoDequeOperations() {
        Deque<String> deque = new LinkedList<>();

        // Add elements to both ends
        deque.addFirst("A"); // front → ["A"]
        deque.addLast("B");  // front → ["A", "B"]
        deque.add("C");      // same as addLast → ["A", "B", "C"]

        // Peek elements without removing
        System.out.println("First: " + deque.peekFirst()); // A
        System.out.println("Last: " + deque.peekLast());   // C

        // Remove elements from both ends
        System.out.println("Removed First: " + deque.removeFirst()); // removes A
        System.out.println("Removed Last: " + deque.removeLast());   // removes C

        // Remaining deque
        System.out.println("Deque now: " + deque); // should contain only B
    }

    // Convert List to Array
    public String[] convertListToArray(List<String> list) {
        // ✅ Recommended way — lets Java size it automatically
        return list.toArray(new String[0]);
    }

    // Create and return a deque of integers
    public Deque<Integer> createIntegerDeque() {
        Deque<Integer> deque = new LinkedList<>();
        deque.addLast(10);
        deque.addLast(20);
        deque.addFirst(5);
        return deque;
    }
}

