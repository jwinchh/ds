// BELOW CODE IS WRITTEN BY ME, 
// FOR WELL STRUCTURED CODE REFER 2ND CODE



// MY CODE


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
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null)
            return root;
        TreeNode[] arr = { null, null, null };
        findNode(root, key, arr);

        if (root.val == key) {
            return deleteNode(root);
        }

        if (arr[1] == null)
            return root;

        if (arr[2].val == -2) {
            TreeNode par = arr[0];
            par.left = deleteNode(par.left);
        } else {
            TreeNode par = arr[0];
            par.right = deleteNode(par.right);
        }

        return root;
    }

    public TreeNode[] findNode(TreeNode root, int key, TreeNode[] arr) {
        if (root == null)
            return arr;
        while (root != null) {
            arr[0] = root;
            if (root.right != null && key == root.right.val) {
                TreeNode dir = new TreeNode(-1);
                arr[1] = root.right;
                arr[2] = dir;
                return arr;
            } else if (root.left != null && key == root.left.val) {
                TreeNode dir = new TreeNode(-2);
                arr[1] = root.left;
                arr[2] = dir;
                return arr;
            }
            if (key < root.val)
                root = root.left;
            else
                root = root.right;
        }
        return arr;
    }

    public TreeNode deleteNode(TreeNode root) {
        if (root.left == null)
            return root.right;
        if (root.right == null)
            return root.left;
        TreeNode main = null;
        TreeNode left = root.left;
        TreeNode right = root.right;
        main = right;
        while (right.left != null)
            right = right.left;
        right.left = left;
        return main;
    }
}






----------------------------------------------------------





// WELL STRUCTURED ONE

class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (root.val == key) return helper(root);

        TreeNode dummy = root;
        while (root != null) {
            if (root.val > key) {
                if (root.left != null && root.left.val == key) {
                    root.left = helper(root.left);
                    break;
                } else {
                    root = root.left;
                }
            } else {
                if (root.right != null && root.right.val == key) {
                    root.right = helper(root.right);
                    break;
                } else {
                    root = root.right;
                }
            }
        }
        return dummy;
    }

    private TreeNode helper(TreeNode root) {
        if (root.left == null) return root.right;
        if (root.right == null) return root.left;

        TreeNode rightChild = root.right;
        TreeNode lastRight = findLastRight(root.left);
        lastRight.right = rightChild;
        return root.left;
    }

    private TreeNode findLastRight(TreeNode root) {
        if (root.right == null) return root;
        return findLastRight(root.right);
    }
}


