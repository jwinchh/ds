import java.util.Stack;

class StockSpanner {
    Stack<int[]> stack;  // Each element is {price, index}
    int index;

    public StockSpanner() {
        stack = new Stack<>();
        index = -1;
    }

    public int next(int price) {
        index++;  // Move to the next day

        // Remove all elements <= current price
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            stack.pop();
        }

        // Find ans using previous greater element's index 
        int ans = stack.isEmpty() ? index+1 : index - stack.peek()[1];

        // Push current price with its index
        stack.push(new int[]{price, index});

        return ans;
    }
}


//new int[]{price, index}

//it is equivalent to

// int[] pair = new int[2];
// pair[0] = price;
// pair[1] = index;
// stack.push(pair);
