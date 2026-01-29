class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int n = nums.length;
        int[] ans = new int[n];
        
        for(int i = 2*n - 2 ; i>=0 ; i--){
            int cur = nums[i%n];
            while(!stack.isEmpty() && cur >= stack.peek()){
                stack.pop();
            }
            if(i<nums.length){
                if(stack.isEmpty()){
                    ans[i] = -1;
                }else{
                    ans[i] = stack.peek();
                }
            }
            stack.push(cur);    
        }
        return ans;
    }   
}
