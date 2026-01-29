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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) { 
        int min = Math.min(p.val, q.val);
        int max = Math.max(p.val, q.val);
        return findLCA(root, min, max);
    }

    public TreeNode findLCA(TreeNode root, int min, int max) {
        if (root == null)
            return null; 
        if (max < root.val) {
            return findLCA(root.left, min, max);
        } 
        if (min > root.val) {
            return findLCA(root.right, min, max);
        }
        return root;
    }
}
