Given a root of Binary Tree, perform the boundary traversal of the tree. 

The boundary traversal is the process of visiting the boundary nodes of the binary tree in the anticlockwise direction, starting from the root.

The boundary of a binary tree is the concatenation of the root, the left boundary, the leaves ordered from left-to-right, and the reverse order of the right boundary.

The left boundary is the set of nodes defined by the following:
The root node's left child is in the left boundary. If the root does not have a left child, then the left boundary is empty.

If a node in the left boundary and has a left child, then the left child is in the left boundary.

If a node is in the left boundary, has no left child, but has a right child, then the right child is in the left boundary.
The leftmost leaf is not in the left boundary.
The right boundary is similar to the left boundary, except it is the right side of the root's right subtree. Again, the leaf is not part of the right boundary, and the right boundary is empty if the root does not have a right child.


/**
 * Definition for a binary tree node. public class TreeNode { int data; TreeNode left; TreeNode
 * right; TreeNode(int val) { data = val; left = null, right = null } }
 */
class Solution {
    boolean isLeaf(TreeNode root){
        return (root.left == null && root.right == null);
    }

    void leftBoundary(TreeNode root, List<Integer> ans){
        TreeNode cur = root.left;
        while(cur != null){
            if(!isLeaf(cur)){
                ans.add(cur.data);
            }

            if(cur.left != null){
                cur = cur.left;
            }else{
                cur = cur.right;
            }
        }
    }
    
    void rightBoundary(TreeNode root, List<Integer> res){
        TreeNode cur = root.right;
        List<Integer> temp = new ArrayList<>();
        while (cur != null) { 
            if (!isLeaf(cur)) {
                temp.add(cur.data);
            }
            if (cur.right != null) {
                cur = cur.right;
            } else {
                cur = cur.left;
            }
        }
        for (int i = temp.size() - 1; i >= 0; --i) {
            res.add(temp.get(i));
        }
    }

    void addLeaves(TreeNode root, List<Integer> res){
        if(isLeaf(root)){
            res.add(root.data);
        }
        if (root.left != null) {
            addLeaves(root.left, res);
        }
        if (root.right != null) {
            addLeaves(root.right, res);
        }
    }


public List<Integer> boundary(TreeNode root) {
    List<Integer> res = new ArrayList<>();
    if(root == null){
        return res;
    }
    if(!isLeaf(root)){
        res.add(root.data);
    }
    leftBoundary(root, res);
    addLeaves(root, res);
    rightBoundary(root, res);
    
    return res;
  }
}
