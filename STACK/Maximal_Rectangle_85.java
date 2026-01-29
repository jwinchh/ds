// ❌ Wrong — there's a logic bug in this line:

// temp = arr;
// You're assigning temp to the same reference as arr, so future changes to arr will also change temp, which causes incorrect behavior.



// ✅ Correct way (copy the array):

// You should copy arr into temp like this:
// temp = arr.clone(); // creates a new copy

class Solution {

    public int[] pse(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> stack= new Stack<>();
        for(int i=0 ;i<n ; i++){
            while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                stack.pop();
            }
            ans[i] = (stack.isEmpty()) ? -1 : stack.peek();
            stack.push(i);
        }
        return ans;
    }

    public int[] nse(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> stack= new Stack<>();
        for(int i=n-1 ;i>=0 ; i--){
            while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                stack.pop();
            }
            ans[i] = (stack.isEmpty()) ? n : stack.peek();
            stack.push(i);
        }
        return ans;
    }

    public int solution(int[] arr){
        int[] nse = nse(arr);
        int[] pse = pse(arr);
        int max = 0;
        for(int i=0 ; i<arr.length ; i++){
            max = Math.max(max , ((nse[i] - pse[i]) - 1)*arr[i]);
        }
        return max;
    }

    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int temp[] = new int[m];
        int arr[] = new int[m];
        int ans = 0;
        for(int i=0 ; i<n ; i++){
            for(int j=0; j<m ; j++){ 
                if(matrix[i][j]!='0'){
                    arr[j] = matrix[i][j]-'0' + temp[j];
                }else{
                    arr[j]=0;
                }
            }
            temp = arr.clone();
        ans = Math.max(ans , solution(arr));
        }

        return ans;
    }
}



// EXPLANATION 

// 🧠 The Trick: Think of Rows as Histograms!
// Instead of solving in 2D directly (which is hard), we convert each row into a histogram — just like a bar graph!

// Then we use the "Largest Rectangle in Histogram" algorithm for each row.

// 🔹 Initial Setup
// We use a heights array that we update row by row.

// If cell is "1" → Add +1 to height

// If cell is "0" → Reset height to 0


// 🧠 Key Idea:
// You’re converting each row to a histogram and solving largest rectangle in histogram for each row.

// Each time you build on the previous row's heights, unless a "0" resets it.


