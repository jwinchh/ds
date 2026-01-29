// BRUTE FORCE
class Solution {
    public String minWindow(String s, String t) {
        int l=0, r=0, n=s.length(), m=t.length();
        int minLen = Integer.MAX_VALUE, sIndex=-1;
        for(int i=0; i<n; i++){
            Map<Character,Integer> map = new HashMap<>(); 
            int count=0;    
            for(int j=0; j<m; j++){
                map.put(t.charAt(j), map.getOrDefault(t.charAt(j),0)+1);
            }
            for(int j=i; j<n; j++){ 
                if(map.getOrDefault(s.charAt(j), 0) > 0){
                    count++;
                }
                map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) - 1);
                if(count == m){
                    if(j-i+1 < minLen){
                        minLen = j-i+1;
                        sIndex = i;
                        break;
                    }
                }
            }
        }

        return (sIndex == -1) ? "" : s.substring(sIndex, sIndex + minLen);
    }
}

// OPTIMAL
class Solution {
    public String minWindow(String s, String t) {

        int r=0, l=0, m=s.length(), n=t.length(), stIndex=-1, minLen=Integer.MAX_VALUE, count=0;
        
        if (n > m) return "";

        Map<Character,Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i),0)+1);
        }

        while(r<m){ 
            if(map.getOrDefault(s.charAt(r),0) > 0){
                count++;
            }
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r),0) - 1);
                while(count == n){ 
                    if(minLen > r-l+1){
                        minLen = r-l+1;
                        stIndex = l;
                    }
                    map.put(s.charAt(l) ,map.get(s.charAt(l))+1);
                    if(map.getOrDefault(s.charAt(l),0) > 0){
                        count--;
                    }
                    l++;
                }            
            r++;
        }

        return (stIndex == -1) ? "" : s.substring(stIndex, stIndex + minLen);
        
    }
}
