class Solution(object):
    def findDisappearedNumbers(self, nums):
        set_= set(nums)
        res = []
        for i in range(1,len(nums)+1):
            if i not in set_:
                res.append(i)
        return res                 