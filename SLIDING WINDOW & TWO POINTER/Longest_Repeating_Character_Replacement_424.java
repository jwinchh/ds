// BRUTE FORCE 
// class Solution {
//     public int characterReplacement(String s, int k) { 
//     int maxlen=0;
//     for(int i=0 ; i<s.length() ; i++){
//         int[] hash = new int[26]; // reset for each new starting point
//         int maxf = 0;
        
//         for(int j=i;j<s.length();j++){
//             hash[s.charAt(j)-'A']++;
//             maxf = Math.max(maxf , hash[s.charAt(j)-'A']);
//             int changes = (j-i+1) - (maxf);
//             if(changes<=k){
//                 maxlen = Math.max(maxlen,j-i+1);
//             }else{
//                 break;
//             }
//         }
//     }  
//     return maxlen;      
//     }
// }


//BETTER
// class Solution {
//     public int characterReplacement(String s, int k) {
//         int maxlen=0, maxfreq=0, n=s.length(), l=0, r=0;
//         int[] hash = new int[26];
//         while(r<n){
//             hash[s.charAt(r)-'A']++;
//             maxfreq = Math.max(maxfreq, hash[s.charAt(r)-'A']);
//             if((r-l+1)-maxfreq > k){
//                 hash[s.charAt(l)-'A']--;
//                 l++;
//                 maxfreq=0; 
//             }
//             maxlen = Math.max(maxlen, r-l+1);
//             r++;
//         }
//         return maxlen;
//     }
// }


//OPTIMAL
class Solution {
    public int characterReplacement(String s, int k) {
        int maxlen=0, maxfreq=0, n=s.length(), l=0, r=0;
        int[] hash = new int[26];
        while(r<n){
            hash[s.charAt(r)-'A']++;
            maxfreq = Math.max(maxfreq, hash[s.charAt(r)-'A']);
            if((r-l+1)-maxfreq > k){
                hash[s.charAt(l)-'A']--;
                l++;
                maxfreq=0; 
            }
            maxlen = Math.max(maxlen, r-l+1);
            r++;
        }
        return maxlen;
    }
}
