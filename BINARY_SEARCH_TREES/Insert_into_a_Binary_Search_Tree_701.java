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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode rootM = root; 
        TreeNode node = new TreeNode(val);
        if (root == null)
            return node;
        while (root.left != null || root.right != null) { 
            if (val < root.val) {
                root = root.left;
            } else {
                root = root.right;
            }
        }
        if (val < root.val)
            root.left = node;
        else
            root.right = node;
        return rootM;
    }
}
