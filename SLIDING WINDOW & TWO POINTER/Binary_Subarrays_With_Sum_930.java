class Solution {

    public int solution(int[] nums , int goal){
        int l=0,r=0,n=nums.length,sum=0,ans=0;
        while(r<n){
            if(nums[r]==1){
                sum++;
            }
            while(l<=r && sum>goal){
                if(nums[l]==1){
                    sum--;
                }
                l++;
            }
        ans += r-l+1;
        r++;
        }
        return ans;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        return solution(nums, goal) - solution(nums, goal-1);
    }
}
