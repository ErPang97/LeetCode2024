class Solution {
    /**
    P:
        Given: 
            - a string s, and a string t
        Want:
            - to return true, if t is an anagram of s,
            - false otherwise
    E:
        pretty clear examples
    D:
        - we could possibly use a map to store char counts for both
        - could be a simpler method with arrays of characters however
        - and sorting, then simply checking that the characters at each index are equal
    A:  
        Approach 1:
        - first check that the lengths are the same
            - return false if not
        - init two different maps of character -> int for both 
        s and t
        - iterate through s and obtain the counts
        - iterate through t and obtain the counts

        - then, check through s that the vals are the same
    C:
     */
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()){
            return false;
        } // base case

        Map<Character, Integer> sCounts = new HashMap<>();
        Map<Character, Integer> tCounts = new HashMap<>();

        for (char c: s.toCharArray()) {
            sCounts.put(c, sCounts.getOrDefault(c, 0) + 1);
        }

        for (char c: t.toCharArray()) {
            tCounts.put(c, tCounts.getOrDefault(c, 0) + 1);
        }

        for (char c: sCounts.keySet()) {
            int sCount = sCounts.get(c);
            int tCount = tCounts.getOrDefault(c, 0);

            if (sCount != tCount) {
                return false;
            }
        }

        return true;
    }
}