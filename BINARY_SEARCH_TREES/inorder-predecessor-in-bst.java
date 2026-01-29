class Solution {

    public TreeNode precedorBST(TreeNode root, TreeNode p) { 
        TreeNode pre = null;

        while (root != null) {

            // Case 1: root value >= p value
            // → root CANNOT be predecessor
            // → predecessor must be on LEFT side
            if (root.val >= p.val) { 
                root = root.left;
            }

            // Case 2: root value < p value
            // → root CAN be predecessor
            else { 
                pre = root;          // store candidate
                root = root.right;  // try to find a closer one
            }
        }
        return pre;
    }
}
