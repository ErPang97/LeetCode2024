class Solution {
    /**
    P:
        - Given: 
            - two strings 
                s and t
        - Want: 
            - to determine if they are isomorphic
                - if the characters in s can be replaced to get t
                - one to one mapping, order of characters is preserved
        - Constraints:
            - s is at least of length 1, and no more than 5*10^4 characters
            - t and s are of equal length
            - s and t can consist of any valid ASCII character
    E:
        - Ex 1:
            - map e to a
            - map g to d
    D:
        - a map should suffice, we can the one string, map 
        to the letters of the letter
    A:
        - idea is pretty simple thanks to the examples
        - iterate through s, and check the corresponding letter in t
            - if s is not in the map, map the char at some index i
            in s, to the char at some index i in t
        - iterate through s again, and construct a new string
        that consists of the letters in s mapped
        - return true if the new string is equal to t
        - false otherwise

        - ADDENDUM, what if instead, we map to a reverse map as well
        - reason being is because it is totally possible with my original approach
        that we can have two letters map to the same output letter
        - we'll want to check if its valid both ways, can I translate from t to s
        and s to t
    C:
     */
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();

        // init and populate sToT
        for (int i = 0; i < s.length(); i++) {
            if (!sToT.containsKey(s.charAt(i))) {
                sToT.put(s.charAt(i), t.charAt(i));
            }
            if (!tToS.containsKey(t.charAt(i))) {
                tToS.put(t.charAt(i), s.charAt(i));
            }
        }

        // StringBuilders
        StringBuilder sMapped = new StringBuilder();
        StringBuilder tMapped = new StringBuilder();
        for (char c: s.toCharArray()) {
            sMapped.append(sToT.get(c));
        }
        for (char c: t.toCharArray()) {
            tMapped.append(tToS.get(c));
        }
        return sMapped.toString().equals(t) && tMapped.toString().equals(s);
    }
}