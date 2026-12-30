class Solution:
    """
    P:
        - Given 
            - nums -> a list of int
            - target -> the value that two numbers in nums must sum up to
        - Want:
            - a list of the indices of the two nums that add up to this result
            - exactly one solution
        - Constraints
            - nums is at least of length 2 and up to 10^4 
            - nums[i] in range [-10^9, 10^9]
            - target shares the same exact range
    E:
        - Examples are clear
    D:
        - potentially a hashmap mapping numbers to indices
    A:
        - the easy brute force approach to this problem is to use
        a double for loop, and checking whether nums[i] + nums[j] = target
            and then return if [i, j]
        - to optimize this, instead, what if we use a map to keep track of indices
        for numbers
            - we can reduce time complexity to O(n) if instead, we, at each index
            check for example, if the difference between target and nums[index] is in
            a map. This represents the index that difference was possibly found in
            - if so, we can return the index of where the differene is stored, and the current index
    C:
    """
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        
        num_to_index = {}
        for i in range(len(nums)):
            diff = target - nums[i]
            if diff in num_to_index:
                return [i, num_to_index.get(diff)]
            num_to_index[nums[i]] = i
        return None