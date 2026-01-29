class Solution {
    public boolean canJump(int[] nums) {
        int maxInd = 0, n=nums.length;
        for(int i=0; i<n; i++){
            if(maxInd >= n-1){
                return true;
            }
            if(maxInd < i){
                return false;
            }
            if(i + nums[i] > maxInd){
                maxInd = i + nums[i];
            }
        }
        return true;
    }
}
