
class Solution {

    public boolean isSymmetric(TreeNode root) {

        if (root == null) {
            return true;
        }

        return isMirror(root.left, root.right);
    }

    public boolean isMirror(TreeNode left, TreeNode right) {

        // Both nodes are empty
        if (left == null && right == null) {
            return true;
        }

        // Only one node is empty
        if (left == null || right == null) {
            return false;
        }

        // Compare values and opposite children
        return left.val == right.val
            && isMirror(left.left, right.right)
            && isMirror(left.right, right.left);
    }
}
