import numpy as np
class Solution(object):
    def smallerNumbersThanCurrent(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        nums = np.array(nums)
        res = []
        for i in nums:
            temp = nums[nums<i]
            res.append(len(temp))
        return res
        