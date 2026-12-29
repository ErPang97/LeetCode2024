class Solution:
    """
    P:
        - Given:    
            - a string s
        - Want:
            - an int -> length of the longest substring
                - a substring, recall is just any consecutive
                subsequence of characters in the string
        - Constraints:
            - 0 <= s.length <= 10^5
            - s can have letters, digits, symbols and spaces
    E:
        - the examples make sense here
    D:
        - can use a map for potentially, for keeping a running total
        number of appearances for a given char, given the substring
        we're considering
        - OR keep track of the last occurrence of a given character
        and update to remove this duplicate
    A:
        - we're going to use two pointers, and effectively, greedily expand
        our substring with the right pointer continuously going forward
        - if at some point, the character at the right pointer is a repeated
        character, update the left pointer to one past the last time
        that character was seen
        - as we expand right pointer, update the max length sequence accordingly
    C:
    """
    def lengthOfLongestSubstring(self, s: str) -> int:
        char_to_last_occurrence = {}
        left = 0
        max_length_substring = 0
        for right in range(len(s)):
            c = s[right]
            if char_to_last_occurrence.get(c, -1) >= left: 
                left = char_to_last_occurrence[c] + 1 # effectively, removing first c from substring
            else:
                max_length_substring = max(max_length_substring, right - left + 1)
            char_to_last_occurrence[c] = right
        return max_length_substring