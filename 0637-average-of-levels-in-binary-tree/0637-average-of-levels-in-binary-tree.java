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
    public void helper(TreeNode root, List<Double> ans){

        Queue<TreeNode> q = new LinkedList<>();
        if(root != null) q.add(root);
        while(q.size() > 0){
            int size = q.size();
            double sum = 0.0;
            for(int i = 0; i < size; i++){
                TreeNode front = q.remove();
                sum += front.val;
                if(front.left != null) q.add(front.left);
                if(front.right != null) q.add(front.right);
            }       
            ans.add(sum/size);
        }
    }

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();
        helper(root,ans);
        return ans; 
    }
}