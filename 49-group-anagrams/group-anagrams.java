class Solution {
    /**
    P:
        - given an array of strings
            - String[] called strs
        - we want to return a List of List of String's
            - where each member of the returned element
            is a list of anagrams
        - Contraints:
            1 <= strs.length <= 10^4 -> input array has at least one member
            0 <= strs[i].length <= 100 -> strings in the input array can be of 0 length all the way up to length 100
            strs[i] -> lowercase English letters -> consists only of english lowercase letters
    E:
        - Example 1 makes sense, as does example's 2 and 3
    D:
        - perhaps a map of some sort
            -> idea: if we sort a string, we can get some canonical representation
            -> a group of anagrams are simply words that can be rearranged from 1 to another in the group
            -> if we sort the letters, they must have the same spelling when sorted
    A:
        - init canonicalToGroup
        - for str in strs:
            canonicalLst = array.sort(strs.toCharArray())
            canonicalStr = StringBuilder()
            for char in canonicalList:
                canonicalStr.add(char+"")
            canonicalStr = canonicalStr.toString()

            if canonicalStr in canonicalToGroup
                add str to canonicalToGroup[canonoicalStr]
            else
                put canonicalStr in canonicalToGroup with 
                new Array and append str
        - init List<List<String>> result, iterate through
        all keys of canonicalToGroup map and add each list to the result
    C:
     */
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> canonToGroup = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        
        for (String str: strs) {
            char[] canonArr = str.toCharArray();
            Arrays.sort(canonArr);

            StringBuilder canonStrBuilder = new StringBuilder();
            for (char c : canonArr) {
                canonStrBuilder.append(c+"");
            }

            String canonString = canonStrBuilder.toString();
            
            if (canonToGroup.containsKey(canonString)) {
                canonToGroup.get(canonString).add(str);
            } else {
                List<String> group = new ArrayList<>();
                group.add(str);
                canonToGroup.put(canonString, group);
            }
            
        }

        for (String key : canonToGroup.keySet()) {
            result.add(canonToGroup.get(key));
        }

        return result;
    }
}