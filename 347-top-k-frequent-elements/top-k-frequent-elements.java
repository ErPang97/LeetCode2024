class Solution {
    /**
    P:
        - Given:
            - nums-> an array of type int[]
            - k -> the number of elements to return in a sorted list
            based on the counts of numbers in array, starting from the most
        - Want:
            - also a list of type int[]
                -> the k most frequent elements 
            - answers can be returned in any order
        - Constraints:
            - 1 <= nums.length <= 10^5 -> guaranteed at least one element in nums
            - -10^4 <= nums[i] <= 10^4 -> nums can range from anything
            - k is at least 1 up to the number of unique elements in array
            - answer is unique
            - time complexity must be O(n log n) -> sorting time
    E:
        - examples are relatively clear
    D:
        - Map, we can use this to store the counts of each element
    A:
        - iterate through the list of nums once, and update the counts as we
        go for each element in nums
        - create a result array of size k
        - sort the input list, using the counts, and return the last k elements
    C:
     */
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numToCount = new HashMap<>();
        for (int num : nums) {
            if (numToCount.containsKey(num)) {
                numToCount.replace(num, numToCount.get(num) + 1);
            } else {
                numToCount.put(num, 1);
            }
        }

        List<Integer> sorted = new ArrayList<>();
        for (int num: numToCount.keySet()) {
            sorted.add(num);
        }

        Collections.sort(sorted, 
            new Comparator<Integer>() {
                // sort in reverse order, based on the counts
                public int compare(Integer o1, Integer o2) {
                    return numToCount.get(o2).compareTo(numToCount.get(o1));
                }
            });

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = sorted.get(i);
        }
        return result;
    }
}