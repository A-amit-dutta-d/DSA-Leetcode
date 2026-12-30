/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int maxPathSum(TreeNode root) {
        if(root.left == null && root.right == null)
            return root.val;
        int[] max = new int[1];
        max[0] = Integer.MIN_VALUE;
        maxPath(root, max);
        return max[0];
    }

    public int maxPath(TreeNode root, int[] max) {
        if (root == null)
            return 0;
        int leftSum = maxPath(root.left, max);
        int rightSum = maxPath(root.right, max);
        leftSum = leftSum < 0 ? 0 : leftSum;
        rightSum = rightSum < 0 ? 0 : rightSum;
        max[0] = Math.max(leftSum + rightSum + root.val, max[0]);

        return root.val + Math.max(leftSum, rightSum);
    }
}