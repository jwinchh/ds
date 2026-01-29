/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/
class Tuple{
    TreeNode node;
    int col;

    public Tuple(TreeNode node, int col){
        this.node = node;
        this.col = col;
    }
}

class Solution {
    public List<Integer> topView(TreeNode root) {
        TreeMap<Integer, TreeNode> map = new TreeMap<>(); 
        Queue<Tuple> q = new ArrayDeque<>();
        q.add(new Tuple(root, 0));
        while(!q.isEmpty()){
            Tuple tuple = q.remove();
            TreeNode node = tuple.node;
            int col = tuple.col;
            if(!map.containsKey(col)){
                map.put(col, node);
            }
            if(node.left != null){
                q.add(new Tuple(node.left, col-1));
            }
            if(node.right != null){
                q.add(new Tuple(node.right, col+1));
            }
        }

        List<Integer> ans = new ArrayList<>();
        for(TreeNode node: map.values()){
            ans.add(node.data);
        }

        return ans;
    }   
}
