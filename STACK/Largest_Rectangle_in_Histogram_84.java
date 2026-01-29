class Solution {

    public int[] nse(int[] arr){
        int n = arr.length;
        Stack<Integer> stack = new Stack<>();
        int[] nse = new int[n];
        for(int i=n-1 ; i>=0 ; i--){
            while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                stack.pop();
            }
        nse[i] = (stack.isEmpty()) ? n : stack.peek();
        stack.push(i);
        }
        return nse;
    }

    public int[] pse(int[] arr){
        int n = arr.length;
        Stack<Integer> stack = new Stack<>();
        int[] pse = new int[n];
        for(int i=0 ; i<n ; i++){
            while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                stack.pop();
            }
        pse[i] = (stack.isEmpty()) ? -1 : stack.peek();
        stack.push(i);
        }
        return pse;
    }


    public int largestRectangleArea(int[] heights) {
        int[] nse = nse(heights);
        int[] pse = pse(heights); 

        int large=0;
        for(int i=0 ; i<heights.length ; i++){
            int x = ((nse[i] - pse[i]) - 1 )*heights[i];
            large = Math.max(large , x);
        }

        return large;
    }
}


// OPTIMAL SOLUTION

class Solution { 
    public int largestRectangleArea(int[] heights) { 

        int maxArea = 0;
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
        int element;
        int nse=0;
        int pse=0; 

        for(int i=0 ; i<n ; i++){
            while(!stack.isEmpty() && heights[i] < heights[stack.peek()]){
                element = stack.peek();
                stack.pop();
                nse = i;
                pse = stack.isEmpty() ? -1 : stack.peek();
                maxArea = Math.max(heights[element] * (nse - pse - 1) , maxArea);
            } 
        stack.push(i);
        }

        while(!stack.isEmpty()){
            nse=n;
            element = stack.peek();
            stack.pop();
            pse = stack.isEmpty() ?  -1 : stack.peek();
            maxArea = Math.max(heights[element] * (nse - pse - 1) , maxArea);
        }

        return maxArea;
    }
}
