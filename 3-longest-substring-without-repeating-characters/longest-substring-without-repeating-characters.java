class Solution {
    /**
    P:
        - Given: 
            - string s
        - Want:
            - to find the int length of the longest substring without duplicate characters
                - recall: substring -> one that is a continuous sequence of characters
                within the string, can be of length 1 all the way to the entire sequence itself
        - Constraints:
            - a string can be empty (length 0) or at most 10^5 characters long
            - s consists of letters, digits, symbols and space
    E:
        - the examples in general are relatively clear
    D:
        - we could potentially use maybe a set or map to keep track of seen letters/counts
    A:
        - Sliding Window problem, since we'll want to explore substring within
        our string
        - we'll use two pointers
        - max length = 0

        - while right < string length
            increment right
            increment count of char at right by 1
            while char at right count > 1 // account for multiple possible 
                decrement count of char at left by 1
                increment left
            check length of substring if its greater than current max and update accordingly

        - return max length
    C:
     */
    public int lengthOfLongestSubstring(String s) {
        
        Map<Character, Integer> charToCounts = new HashMap<>();
        int left = 0;
        int right = 0;

        if (s.length() == 0) { // base case when length is 0
            return 0;
        }

        int maxLength = 1;
        char leftChar = s.charAt(left);

        while (right < s.length()) {
            char rightChar = s.charAt(right);
            charToCounts.put(rightChar, charToCounts.getOrDefault(rightChar, 0) + 1);
            while(charToCounts.get(rightChar) > 1) { // found a duplicate, so decrement left count and increment left
                leftChar = s.charAt(left);
                charToCounts.replace(leftChar, charToCounts.get(leftChar) - 1);
                left++;
            }
            maxLength = Math.max(right - left + 1, maxLength);
            right++;
        }

        return maxLength;
    }
}