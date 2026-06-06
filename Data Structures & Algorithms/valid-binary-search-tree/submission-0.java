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
    public boolean isValidBST(TreeNode root) {
        return valide(root, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
    }

    private boolean valide(TreeNode root, double LEFT, double RIGHT){
        if(root == null) return true;
        if (!(root.val < RIGHT && root.val > LEFT)){
            return false;
        }
        return valide(root.left, LEFT, root.val) &&
                valide(root.right, root.val, RIGHT);
    }
}
