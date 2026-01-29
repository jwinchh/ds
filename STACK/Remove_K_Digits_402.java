// STACK CONTAINING INTEGER

class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<num.length();i++){
            while(!st.isEmpty() && st.peek()>num.charAt(i)  && k>0){
                st.pop();
                k--;
            }
            st.push(num.charAt(i) );
        }
        while(k>0 && !st.isEmpty()) {
            st.pop();
            k--;
        }
        String res="";
        while(!st.isEmpty()){
            res+=st.pop();
        }
        StringBuilder sb = new StringBuilder(res).reverse();
        while(sb.length()>0 && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        return sb.length()>0?sb.toString():"0";
    }
}


// STORING STACK CONTAINING CHARACTER 

// class Solution {
//     public String removeKdigits(String num, int k) {
//         Stack<Integer> st = new Stack<>();
//         for(int i=0;i<num.length();i++){
//             while(!st.isEmpty() && st.peek()>num.charAt(i)-'0' && k>0){
//                 st.pop();
//                 k--;
//             }
//             st.push(num.charAt(i)-'0');
//         }
//         while(k>0 && !st.isEmpty()) {
//             st.pop();
//             k--;
//         }
//         String res="";
//         while(!st.isEmpty()){
//             res+=st.pop();
//         }
//         StringBuilder sb = new StringBuilder(res).reverse();
//         while(sb.length()>0 && sb.charAt(0)=='0'){
//             sb.deleteCharAt(0);
//         }
//         return sb.length()>0?sb.toString():"0";
//     }
// }
