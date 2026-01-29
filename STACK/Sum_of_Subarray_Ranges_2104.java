class Solution {

    public int[] nse(int[] arr){
        int n = arr.length; 
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>(); 
            for(int i = n-1 ; i>=0 ; i--){ 
                while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                    stack.pop();
                }
                ans[i] = (stack.isEmpty()) ? n : stack.peek();
                stack.push(i);
            }
        return ans;
    }

    public int[] pse(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();
            for(int i = 0 ; i <= n-1 ; i++){ 
                while(!stack.isEmpty() && arr[i] < arr[stack.peek()]){
                    stack.pop();
                }
                ans[i] = (stack.isEmpty()) ? -1 : stack.peek();
                stack.push(i);
            }
        return ans;
    }
    
    public int[] nge(int[] arr){
        int n = arr.length; 
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>(); 
            for(int i = n-1 ; i>=0 ; i--){ 
                while(!stack.isEmpty() && arr[i] >= arr[stack.peek()]){
                    stack.pop();
                }
                ans[i] = (stack.isEmpty()) ? n : stack.peek();
                stack.push(i);
            }
        return ans;
    }

    public int[] pge(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();
            for(int i = 0 ; i <= n-1 ; i++){ 
                while(!stack.isEmpty() && arr[i] > arr[stack.peek()]){
                    stack.pop();
                }
                ans[i] = (stack.isEmpty()) ? -1 : stack.peek();
                stack.push(i);
            }
        return ans;
    }


    public long subArrayRanges(int[] nums) {

        long sum = 0;
        int n = nums.length;

        int[] nse = nse(nums);
        int[] pse = pse(nums);
        int[] nge = nge(nums);
        int[] pge = pge(nums);

        int[] minRight = new int[n];
        int[] minLeft = new int[n];
        int[] maxRight = new int[n];
        int[] maxLeft = new int[n];

        for(int i = 0 ; i < n ; i++){
            minRight[i] = nse[i] - i;
            minLeft[i] = i - pse[i];
            maxRight[i] = nge[i] - i;
            maxLeft[i] = i - pge[i];

            sum += 1L*maxRight[i]*maxLeft[i]*nums[i] - 1L*minRight[i]*minLeft[i]*nums[i] ;
        }

        return sum;
    }
}
