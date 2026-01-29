// BRUTE FORCE (USING RECURSSION)

class Solution {

    public boolean func(String s, int ind, int count){
        if(count < 0) return false;
        if(ind == s.length()) return (count == 0);
        if(s.charAt(ind) == '(') return func(s, ind+1, count+1);
        if(s.charAt(ind) == ')') return func(s, ind+1, count-1);
        
        // s.charAt(ind) == '*'
        return func(s, ind+1, count+1) || func(s, ind+1, count-1) || func(s, ind+1, count);
    }

    public boolean checkValidString(String s) {
        return func(s, 0, 0);
    }
    
}

// ---------------------------------------------------------------------------------------------------
// OPTIMAL

/**
 * Solution class to check the validity of a string containing '(', ')', and '*' characters.
 * 
 * A string is valid if:
 * - Every '(' has a matching ')'.
 * - '*' can be treated as '(', ')' or an empty string.
 */
class Solution {

    /**
     * Checks whether the given string is valid based on the following rules:
     * - '(' and ')' must be balanced.
     * - '*' can represent '(', ')' or be empty.
     * 
     * Approach:
     * We track the range of possible open parentheses counts using two variables:
     * - min: Minimum possible number of open '(' at the current position.
     * - max: Maximum possible number of open '(' at the current position.
     * 
     * If at any point max becomes negative, it means there are too many ')' and the string is invalid.
     * At the end, min must be zero for the string to be valid.
     * 
     * @param s Input string containing '(', ')', and '*' characters.
     * @return true if the string can be valid, false otherwise.
     */
    public boolean checkValidString(String s) {
        int min = 0;  // Minimum possible open '(' count
        int max = 0;  // Maximum possible open '(' count
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                // '(' increases both min and max open parentheses
                min++;
                max++;
            } else if (c == ')') {
                // ')' decreases both min and max open parentheses
                min--;
                max--;
            } else { // c == '*'
                // '*' can be treated as:
                // - '(' -> increase max
                // - ')' -> decrease min
                // - empty -> leave min/max unchanged
                min--;
                max++;
            }

            // Ensure min is not negative (cannot have less than zero open '(')
            if (min < 0) {
                min = 0;
            }

            // If max goes below zero, too many ')', so the string is invalid
            if (max < 0) {
                return false;
            }
        }

        // String is valid only if min is zero at the end
        return (min == 0);
    }
}
