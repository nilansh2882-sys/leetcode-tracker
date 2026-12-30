class Solution:
    def getRow(self, rowIndex: int) -> List[int]:
        res =[1]*(rowIndex+1)
        val = 1
        for i in range(1,rowIndex):
            val = val * (rowIndex - i + 1) // i
            res[i] = val
        return res
