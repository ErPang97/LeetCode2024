class Solution:
    """
    P
        - Given
            - nums -> a list of ints
            - an int k -> this value is used to ensure
            that two indice are within k spots apart
        - Want:
            - a bool
                - true if there are two indices that are DISTINCT
                i and j, st nums[i] == nums[j] and abs(i - j) <= k
        - Constraints
            - 1 <= nums.length <= 10^5
            - nums[i] in range [-10^9, 10^9]
            - 0 <= k <= 10^5
    E
        - example 1 
            - makes sense, i = 0, j = 3 -> def <= 3
        - example 2
            - i = 2 and j = 3
        - example 3
            - makes sense as well
    D
        - we could use a map to keep track of last
        occurrence of a number
    A
        - brute force algo would be to use two for loops
        and simply check i != j and abs(i - j) <= 3
        - however, better approach is to iterate through nums
        and check for the last occurrence of a value
        - if that last occurrence and current index is not
        equal and the diff less than or equal to k
        simply return true
        - no matter what, update num_to_last_occ to 
        current index because a future occurrence of 
        that number may be closer

        if after iteration, none found, return false
    C
    """
    def containsNearbyDuplicate(self, nums: list[int], k: int) -> bool:
        num_to_last_occ = {}
        for i in range(len(nums)):
            current = nums[i]
            if current in num_to_last_occ:
                if abs(num_to_last_occ[current] - i) <= k:
                    return True
            num_to_last_occ[current] = i 
        return False