class Solution {

    public int[] findNSE(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int[] nse = new int[n];
        for(int i = n-1 ; i >=0 ;i--){ 
            while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                stack.pop();
            }
            nse[i] = (stack.isEmpty()) ? n : stack.peek();
            stack.push(i);
        }
        return nse;
    }

    public int[] findPSE(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int[] pse = new int[n]; 
        for(int i = 0 ; i < n ;i++){ 
            while(!stack.isEmpty() && arr[i] < arr[stack.peek()]){
                stack.pop();
            }
            pse[i] = (stack.isEmpty()) ? -1 : stack.peek();
            stack.push(i);
        }
        return pse;
    }

    public int sumSubarrayMins(int[] arr) {
        long sum = 0;
        int mod = 1000_000_007;
        int n = arr.length;

        int[] pse = findPSE(arr);
        int[] nse = findNSE(arr);
 
        for(int i=0 ; i<n ; i++){
            int left = i - pse[i] ;
            int right = nse[i] - i ;
            sum = (sum + (1L*right*left*arr[i])%mod)%mod;
        }
        
        return (int)sum;
    }
}
