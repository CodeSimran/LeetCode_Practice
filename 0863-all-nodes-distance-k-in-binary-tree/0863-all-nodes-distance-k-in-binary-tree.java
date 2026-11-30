/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {

    Map<Integer, TreeNode> hm = new HashMap<>();

    public void createPath(TreeNode root) {
        if (root == null) return;

        if (root.left != null)
            hm.put(root.left.val, root);

        if (root.right != null)
            hm.put(root.right.val, root);

        createPath(root.left);
        createPath(root.right);
    }

    public void subTreeAns(TreeNode root, int pos, List<Integer> ans) {
        if (root == null) return;

        if (pos == 0) {
            ans.add(root.val);
            return;
        }

        subTreeAns(root.left, pos - 1, ans);
        subTreeAns(root.right, pos - 1, ans);
    }

    public void nonSubTreeAns(TreeNode curr, int pos, List<Integer> ans) {
        if (pos < 0 || curr == null) return;

        TreeNode parNode = hm.get(curr.val);
        if (parNode == null) return;

        if (pos == 1) {
            ans.add(parNode.val);
            return;
        }

        if (parNode.left == curr)
            subTreeAns(parNode.right, pos - 2, ans);
        else
            subTreeAns(parNode.left, pos - 2, ans);

        nonSubTreeAns(parNode, pos - 1, ans);
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();

        createPath(root);
        subTreeAns(target, k, ans);
        nonSubTreeAns(target, k, ans);

        return ans;
    }
}