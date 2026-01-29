// BRUTE FORCE
class Solution {
    public int[] singleNumber(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
            if(map.getOrDefault(nums[i], 0) >= 2){
                map.remove(nums[i]);
            }
        } 
        int[] ans = new int[map.size()];
        int i = 0;
        for (int key : map.keySet()) {
            ans[i++] = key;
        }
        return ans;
    }   
}

// OPTIMAL 
class Solution {
    public int[] singleNumber(int[] nums) {
        
        int xor=0;
        for(int i=0; i<nums.length; i++){
            xor = xor ^ nums[i];
        }

        // GIVES THE RIGHTMOST SET BIT
        // THE RIGHTMOST SET BIT INDICATES THAT BIT DIFFERS IN 2 UNIQUE NUMBER
        int rMost = (xor & (xor-1)) ^ xor;  // int rMost= xor & (-xor);  -> (SIMILAR TO : (xor & (xor-1)) ^ xor )
        
        int b1=0, b2=0;
        for(int i=0; i<nums.length; i++){
            if((nums[i] & rMost) != 0){
                b1 = b1 ^ nums[i];
            }else{
                b2 = b2 ^ nums[i];
            }   
        }

        int[] ans = new int[]{b1, b2};

        return ans;
    }
}
