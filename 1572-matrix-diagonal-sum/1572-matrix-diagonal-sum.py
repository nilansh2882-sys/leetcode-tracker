class Solution:
    def diagonalSum(self, mat: List[List[int]]) -> int:
        sum = 0
        for i in range(len(mat)):
            sum += mat[i][i]
        j= len(mat[0])-1
        for i in range(len(mat)):
            sum += mat[i][j]
            j-=1
        if len(mat[0])%2 != 0:
            sum -= mat[len(mat)//2][len(mat)//2]
        return sum 