class Solution {

    public TreeNode successorBST(TreeNode root, TreeNode p) { 
        TreeNode succ = null;

        while (root != null) {

            // Case 1: p is greater or equal → successor must be on the RIGHT
            if (p.val >= root.val) {
                root = root.right;
            }

            // Case 2: root is greater → possible successor
            else {
                succ = root;        // store candidate
                root = root.left;   // try to find smaller one
            }
        }
        return succ;
    }
}
