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
    int maxWidth=0;
    Map<Integer, Integer> map = new HashMap();
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null)return maxWidth;

        dfs(root, 0 , 0);
        return maxWidth;
    }
    public void dfs(TreeNode node, int level, int pos)
    {
        if(node == null)
        return ;

        map.putIfAbsent(level, pos);
        int currW = pos - map.get(level) + 1;
        if(currW > maxWidth)maxWidth = currW;
        dfs(node.left, level + 1, pos*2);
        dfs(node.right, level + 1, pos*2 + 1);
    }
}