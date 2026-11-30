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
    public int maxAncestorDiff(TreeNode root) {
        return solve(root, 0, 1000000000);
    }

    private int solve(TreeNode root, int mx, int mn) {
        if (root == null) return 0;
        mx = Math.max(mx, root.val);
        mn = Math.min(mn, root.val);
        return Math.max(Math.max(solve(root.left, mx, mn), solve(root.right, mx, mn)), mx - mn);
    }
}