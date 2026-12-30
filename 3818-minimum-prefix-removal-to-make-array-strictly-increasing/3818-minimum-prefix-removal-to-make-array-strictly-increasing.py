from typing import List

class Solution:
    def minimumPrefixLength(self, nums: List[int]) -> int:
        n = len(nums)
        i = n - 1

        # Find longest strictly increasing suffix
        while i > 0 and nums[i - 1] < nums[i]:
            i -= 1

        return i
