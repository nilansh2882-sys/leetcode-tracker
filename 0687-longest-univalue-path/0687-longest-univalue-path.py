# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def longestUnivaluePath(self, root: Optional[TreeNode]) -> int:
        self.ans = 0
        def ee(node):
            if not node:
                return 0
            left = ee(node.left)
            right = ee(node.right)
            left_p = right_p = 0
            if node.left and node.left.val == node.val:
                left_p = left + 1
            if node.right and node.right.val == node.val:
                right_p = right + 1
            
            self.ans = max(self.ans,right_p + left_p)
            return max(left_p,right_p)
        ee(root)
        return self.ans