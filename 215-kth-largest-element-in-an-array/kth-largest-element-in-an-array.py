class Solution:
    """
    P: 
        Given:
            nums -> a list of ints
            k -> a int, representing the rank of largest element in array

        Want: 
            kth_largest element in the array (sorted order not distinct)
        
        Constraint:
            Solve this, without sorting
            1 <= k <= nums.length <= 10^5
            -10^4 <= nums[i] <= 10^4

    E:
        i.e. 1:
            - nums sorted looks like -> [1, 2, 3, 4, 5, 6]
            - k=2 highest number is clearly 5, as it's the second to last number
        i.e. 2:
            = nums sorted looks like -> [1, 2, 2, 3, 3, 4, 5, 5, 6]
            - k = 4 highest num looks to be 4 as it's the 4th away from end of sorted list
    
    D:
        - a priority queue/max heap might be useful here

    A:
        - convert list into a max heap
        - pop the top of the array k times, and return the last popped element
    """
    def findKthLargest(self, nums: list[int], k: int) -> int:
        pq = nums
        heapq.heapify_max(nums)
        i = 0
        val = 0
        while i < k:
            val = heapq.heappop_max(nums)
            i+=1
        return val

        