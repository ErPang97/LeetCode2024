class Solution {
    /**
    P:
        - Given 
            - int[] numbers that is already sorted in non-decreasing order
            - target -> int, a number we want the values to sum up to
            - can assume exactly one solution

        - Want
            - to find a two numbers that add up to target and return
            the indices of the two, as an int[] of length 2
        
        - Constraints:
            - only use constant extra space, and cannot
            use the same element twice
            - numbers is at least length 2
            - numbers[i] in range -1000 to 1000
            - target in range -1000 to 1000 as well

    E:
        - examples make sense
    D
        - a classic approach would use a hashmap of course,
        but we want to avoid using additional space
    A
        - instead, what if we try two pointers?
        - the reasoning behind this is, well, our array is sorted for one
        - if the sum of two numbers is less than the target, we'll want to
        somehow increase the value of the sum, this would involve of course picking
        a number to the right of the values we had already chosen
        - on the other hand, if a sum is too large, we'll want to decrease the sum 
        by moving one of our numbers to a smaller number
        - What if in the beginning we start our two pointers at the two extremes?
        - ALGO
        - init left = 0 and right = numbers.length - 1
        - while left < right:
            if (sum(nums[left], nums[right]) < target) {
                left++ (find the next largest number)
            } else if (sum is > target) {
                right--;
            } else { // sum == target
                return [left, right]
            }
        - return null
        (ADDENDUM: 1-indexed array so increment both left and right by 1 before returning)
    C:
     */
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum < target) {
                left++;
            } else if(sum > target) {
                right--;
            } else { // sum == target
                return new int[]{left + 1, right + 1};
            }
        }

        return null; // default none found
    }
}