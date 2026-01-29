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
    int ind = 0;
    public TreeNode bstFromPreorder(int[] preorder) {
        return build(preorder, Integer.MAX_VALUE);
    }

    public TreeNode build(int[] preorder, int ub){ 
        if(ind == preorder.length || preorder[ind] > ub) return null;
        TreeNode node = new TreeNode(preorder[ind]); 
        ind++;
        node.left = build(preorder, node.val);
        node.right = build(preorder, ub);
        return node;
    }
}




--------------------------------------------------------------------


//MY CODE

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
    public TreeNode bstFromPreorder(int[] preorder) { 
        TreeNode root = new TreeNode(preorder[0]);
        TreeNode main = root;
        for(int i=1; i<preorder.length; i++){
            TreeNode cur = new TreeNode(preorder[i]);
            TreeNode temp = main;
            while(true){
                if(cur.val < temp.val){
                    if(temp.left == null){
                        temp.left = cur;
                        break;
                    }  
                    temp = temp.left;
                }else {
                    if(temp.right == null){
                        temp.right = cur;
                        break;
                    } 
                    temp = temp.right;
                }
            }
        }
        return main;
    }
}
