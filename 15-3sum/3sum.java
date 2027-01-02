class Solution {
    /**
    P
        Given:  
            - an int[] sums
        
        Want:
            - return all triplets, [nums[i], nums[j], nums[k]]
            where i != j != k, and the nums[i] + nums[j] + nums[k] == 0
            - List of List of integers
        
        Important:
            - no duplicate triplets in the set

        Constraints:
            - nums.length is at least 3
            - nums[i] in range -10^5 to 10^5

    E
        - the examples are pretty clear
    D
        - no extra DS needed; we could use 
        a Map or a Set as one way to handle duplicates
    A
        - we can handle this problem similar to a two-sum problem
        - firstly, to handle duplicates we can sort the list, which
        should help with the following idea
        - first idea I have is we have an outer iteration through 
        nums
            - given a current index, in this outer iteration, I can convert this to a
            two-sum problem by "removing" the value given, and pretending that the negative
            of that value is the target of a two-sum for the remaining values in the array
            AFTER this number
            - we then perform a classic two sum on the remaining ints, to find the nums that
            add up to that "-removed" value, and add that triplet
                - however, we do want to make sure not to add duplicates here
                - we'll want to make sure that, if using a two pointer approach
                that we update left and right to make sure that they're not equal to that
                previous left or right vals
            - to avoid duplicates, after we've completed our iteration, we want to update
            the outer pointer to a new number that isn't equal to this value
    C
    
     */
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int i = 0;
        while (i < nums.length) {
            int target = -nums[i];
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[left] + nums[right];
                if (sum < target) {
                    left++;
                } else if(sum > target) {
                    right--;
                }
                else { // the sum is negative of removed (sum == -removed)
                    List<Integer> triple = new ArrayList<>();
                    triple.add(-target);
                    triple.add(nums[left]);
                    triple.add(nums[right]);

                    result.add(triple);

                    int originalLeft = nums[left];
                    int originalRight = nums[right];
                    while(left < nums.length && nums[left] == originalLeft) left++;
                    while(right >= 0 && nums[right] == originalRight) right--;
                }
            }
            while(i < nums.length && nums[i] == -target) i++;
        }

        return result; 
    }
}