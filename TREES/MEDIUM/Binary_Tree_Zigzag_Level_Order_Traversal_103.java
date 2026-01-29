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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root == null){
            return ans;
        }
        q.add(root);
        boolean leftToRight = true;
        while(!q.isEmpty()){
            int cnt = q.size();
            Deque<Integer> level = new LinkedList<>();
            for(int i=0; i<cnt; i++){
                TreeNode node = q.remove();
                if(leftToRight) level.addLast(node.val);
                else level.addFirst(node.val);

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }
            ans.add(new ArrayList<>(level));
            leftToRight = !leftToRight;
        }
        return ans;
    }
}
