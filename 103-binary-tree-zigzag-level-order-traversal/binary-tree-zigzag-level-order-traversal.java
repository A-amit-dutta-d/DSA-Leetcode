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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);
        boolean cnt = true;
        while (!q.isEmpty()) {

            int n = q.size();
            Integer[] temp = new Integer[n];

            for (int i = 0; i < n; i++) {

                var x = q.poll();

                if (x.left != null)
                    q.offer(x.left);
                if (x.right != null)
                    q.offer(x.right);

                if (cnt) {
                    temp[i] = x.val;
                } else {
                    temp[n - i - 1] = x.val;
                }
            }

            cnt = !cnt;
            List<Integer> list = Arrays.asList(temp);
            ans.add(list);
        }

        return ans;
    }
}