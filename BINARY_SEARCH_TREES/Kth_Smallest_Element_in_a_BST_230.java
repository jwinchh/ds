class Solution {

    int c = 0;

    public int kthSmallest(TreeNode root, int k) {
        return inorder(root, k);
    }

    public int inorder(TreeNode root, int k) {
        if (root == null)
            return -1;

        int right = inorder(root.right, k);
        if (left != -1)
            return left;

        c++;
        if (c == k)
            return root.val;

        return inorder(root.left, k);
    }
}

//     5
//    / \
//   3   7
//  / \
// 2   4
//    / 
//   3.5
