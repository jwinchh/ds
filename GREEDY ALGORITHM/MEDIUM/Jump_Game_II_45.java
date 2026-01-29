
// 45. Jump Game II
// You are given a 0-indexed array of integers nums of length n. You are initially positioned at index 0.
// Each element nums[i] represents the maximum length of a forward jump from index i. In other words, if you are at index i, you can jump to any index (i + j) where:
// Return the minimum number of jumps to reach index n - 1. The test cases are generated such that you can reach index n - 1.


// BRUTE FORCE - USING RECURSION (GENERATE ALL SOLUTION AND PICK MIN ONE)
class Solution {

    public int solution(int ind , int jumps, int[] nums){
        int n = nums.length;
        if(ind >= n-1){
            return jumps;
        }

        int min = Integer.MAX_VALUE;
        for(int i=1; i<= nums[ind]; i++){
            min = Math.min(min, solution(ind+i, jumps+1, nums));
        }
        return min;
    }

    public int jump(int[] nums) { 
        return solution(0, 0, nums);
    }
    
}


// OPTIMAL

class Solution {
    public int jump(int[] nums) {
        int l=0,r=0,n=nums.length,jumps=0;
        while(r < n-1){
            int farthestJump = 0;
            for(int i=l; i<=r; i++){
                farthestJump = Math.max(farthestJump, i + nums[i]);
            }
            l = r+1;
            r = farthestJump;
            jumps++;
        }
        return jumps;
    }
}
