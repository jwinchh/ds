
// BETTER SOLUTION (NOT OPTIMAL)

// class Solution {
//     public int totalFruit(int[] fruits) {
//         Map<Integer,Integer> map = new HashMap<>();
//         int r=0,l=0,maxlen=0,n=fruits.length;
//         while(r<n){
//             map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);
//             if(map.size()>2){
//                 while(map.size()!=2){ 
//                     map.put(fruits[l],map.get(fruits[l])-1);
//                     if( map.get(fruits[l]) == 0 ){
//                         map.remove(fruits[l]);
//                     }
//                     l++;
//                 }
//             }
            
//             maxlen = Math.max(maxlen , r-l+1);
//             r++;
//         }
//         return maxlen;
//     }
// }

// ---------------------------------------------------------------------------------

// OPTIMAL SOLUTION

// class Solution {
//     public int totalFruit(int[] fruits) {
//         Map<Integer,Integer> map = new HashMap<>();
//         int r=0,l=0,maxlen=0,n=fruits.length;
//         while(r<n){
//             map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);
//             if(map.size()>2){
                 
//                     map.put(fruits[l],map.get(fruits[l])-1);
//                     if( map.get(fruits[l]) == 0 ){
//                         map.remove(fruits[l]);
//                     }
//                     l++;

//             }
            
//             maxlen = Math.max(maxlen , r-l+1);
//             r++;
//         }
//         return maxlen;
//     }
// } 

// ------------------------------------------------------------------------------

// OPTIMAL II

class Solution {
    public int totalFruit(int[] fruits) {
        int r=0,l=0,n=fruits.length ,maxlen=0;
        Map<Integer,Integer> map = new HashMap<>();
        while(r<n){
            if(map.size()<2 || map.containsKey(fruits[r]) ){
                map.put( fruits[r] , r);
            }else if( !map.containsKey(fruits[r])){
               // Find the fruit with the smallest index (the leftmost fruit)
                int minIndex = Integer.MAX_VALUE;
                int fruitToRemove = -1;
                for (int key : map.keySet()) {
                    if (map.get(key) < minIndex) {
                        minIndex = map.get(key);
                        fruitToRemove = key;
                    }
                }
                map.remove(fruitToRemove);
                l = minIndex + 1;
                map.put(fruits[r], r);
            }
            maxlen = Math.max(r-l+1 , maxlen);
            r++;
        }
        return maxlen;
    }
}

// ---------------------------------------------------------------------------


