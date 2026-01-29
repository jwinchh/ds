class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0 ; i < n; i++) {
            int cur = asteroids[i];

            while (!stack.isEmpty() && cur*stack.peek() < 0 && cur < 0) {
                if (Math.abs(cur) > Math.abs(stack.peek())) {
                    stack.pop();  
                }else if(Math.abs(cur) < Math.abs(stack.peek())){
                    cur = 0;
                    break;
                }else{
                    cur = 0;
                    stack.pop();
                    break;
                }
            }
            
            if(cur != 0){
                stack.push(cur);
            }
 
        }
 
        int x = stack.size();
        int[] ans = new int[x];
        int j = x-1;
        while (!stack.isEmpty()) {
            ans[j--] = stack.pop();
        }

        return ans;
    }
}

