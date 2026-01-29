class Solution {
    public int numberOfSubstrings(String s) {
        int[] lastSeen = new int[3];
        lastSeen[0] = -1;
        lastSeen[1] = -1;
        lastSeen[2] = -1;

        int count=0;

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            lastSeen[ch - 'a'] = i;

            // HERE EVEN IF U NOT WRITE THE IF CONDITION THE CODE WILL WORK
            // BECAUSE , WHEN THERE IS CHARECTOR WHICH IS NOT SEEN I.E -1 , 
            // THE Math.min(...) WILL GIVE -1 , THEN THERE IS +1 WHICH WILL 
            // CANCEL AND MAKE IT 0, THE COUNT GETS ADD TO 0, SO CODE WILL WORK
            if(lastSeen[0] != -1 && lastSeen[1] != -1 && lastSeen[2] != -1){
                count += (1 + Math.min(lastSeen[0],Math.min(lastSeen[1],lastSeen[2])));
            }
        }

        return count;
    }
}
