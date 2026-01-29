class Solution {
    public int solution(int[] nums, int k){
        int l=0, r=0, n=nums.length,c=0,ans=0;
        while(r<n){
            if(nums[r]%2==1){
                c++;
            }
            
            while(c>k){ 
                if(nums[l]%2==1){
                    c--; 
                }
                l++;
            }
            ans += r-l+1;
            r++;
        }
        return ans;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return solution(nums, k) - solution(nums, k-1) ;
    }
}

