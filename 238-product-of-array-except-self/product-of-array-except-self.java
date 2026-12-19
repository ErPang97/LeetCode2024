class Solution {
    /**
    P:
        Given:
            - an int[] nums -> a list of numbers to compute a product from
        Want:
            - to return an int[] array, of effectively the same length
            such that the value stored at some index i, is the product of
            all numbers in nums, except for nums[i]
        Constraints:
            - guaranteed at least two nums, but at most 10^5 nums
            - any val in nums is in [-30, 30]
            - answer[i] is guaranteed to fit in a 32-bit integer
            - must be solved in O(n) without a division operator
            - if possible O(1) space complexity
    E:
        Examples are relatively clear
    D:
         
    A:
        Brute Force Approach or clearest approach
        - obviously we can compute this trivially by computing
        the product of the entire array and then to get the answers 
        array, we'd iterate through and store at answers[i] = product/nums[i]
        - but we want to AVOID using the division operator.
        - to handle that, we can brute force it by using a double for loop:

            for i in range (len(nums)):
                answer[i] = 1
                for j in range(len(nums)):
                    if i == j:
                        continue
                    answer[i] = answer[i] * nums[j] 
            return answer

        - but this is clearly O(n^2) so we'd need to cut the time complexity in half somehow
        - we'll also try and think with O(1) additional space in mind, except
        for result array
    C:
     */ 
    public int[] productExceptSelf(int[] nums) {
        // int[] prefix = new int[nums.length]; // for some index i, we're computing the values that appear before some
        //                                      // nums[i]
        // int[] suffix = new int[nums.length]; // for some index i, we're computing the values that appear after some
        //                                      // nums[i]

        // for (int i = 0; i < nums.length; i++) { // calculate prefix
        //     if (i == 0) {
        //         prefix[i] = 1; // of course no prefix for first number
        //     } else {
        //         prefix[i] = prefix[i - 1] * nums[i - 1]; // the val at prefix[i] is the previous prefix, times the val at nums[i - 1], as for this number, we want to include that number in the product
        //     }
        // }

        // for (int i = nums.length - 1; i >= 0; i--) { // calculate suffix values
        //     if (i == nums.length - 1) {
        //         suffix[i] = 1; // of course no suffix for last number
        //     } else {
        //         suffix[i] = suffix[i + 1] * nums[i + 1]; // the val at suffix[i] is the previous suffix, times the val at nums[i + 1], as we want to include that number in the product
        //     }
        // }
        // int[] result = new int[nums.length];
        // for (int i = 0; i < nums.length; i++) {
        //     result[i] = prefix[i] * suffix[i];
        // }

        // Now if we want O(n) time, and O(1) space, we can do this without pre-computing prefix/suffixes
        // and instead calculate that as we go.

        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) { // compute prefixes as we go
            if (i == 0) {
                result[i] = 1;
            } else {
                result[i] = result[i - 1] * nums[i - 1]; 
            }
        }

        int after = 1;
        for (int i = nums.length - 1; i >= 0; i--) { 
            // compute suffixes by using an intermediate int
            if (i == nums.length - 1) {
                result[i] = result[i] * after;
            }
            else {
                after = after * nums[i + 1];
                result[i] = result[i] * after;
            }
        }

        return result;
    }
}