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

class BSTIterator {
    Stack<TreeNode> st = new Stack<>();
    boolean reverse = true;
    // reverse -> true -> before (descending)
    // reverse -> false -> after (ascending)

    public BSTIterator(TreeNode root, boolean isReverse) {
        reverse = isReverse;
        pushAll(root);
    }

    public int next() {
        TreeNode root = st.pop();
        if (reverse) {
            pushAll(root.left);
        } else {
            pushAll(root.right);
        }
        return root.val;
    }

    public void pushAll(TreeNode root){
        while(root != null){
            st.push(root);
            if(reverse){
                root = root.right;
            }else{
                root = root.left;
            }
        }
    }
}

class Solution {
    public boolean findTarget(TreeNode root, int k) {
        if (root == null)
            return false;
        BSTIterator l = new BSTIterator(root, false);
        BSTIterator r = new BSTIterator(root, true);
        int i = l.next();
        int j = r.next();
        while (i < j) {
            if ((i + j) == k) {
                return true;
            }else if ((i + j) < k) {
                i = l.next();
            } else {
                j = r.next();
            }
        }
        return false;
    }
}
