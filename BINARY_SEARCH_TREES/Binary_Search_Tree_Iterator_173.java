

METHOD - 1


class BSTIterator {

    Queue<TreeNode> q = new LinkedList<>();
    public void inorder(TreeNode root){
        if(root == null) return;
        inorder(root.left);
        q.add(root);
        inorder(root.right);
    }
    public BSTIterator(TreeNode root) {
        inorder(root);
    }
    
    public int next() {
        TreeNode node = q.poll();
        return node.val;
    }
    
    public boolean hasNext() {
        return (q.size() > 0);
    }
}




------------------------------------------------------------




OPTIMISED CODE



class BSTIterator {

    Stack<TreeNode> st = new Stack<>();
    public BSTIterator(TreeNode root) { 
        pushLeft(root);
    }
    
    public int next() {
        TreeNode node = st.pop(); 
        if(node.right != null){ 
            pushLeft(node.right);
        }
        return node.val;
    }
    
    public boolean hasNext() {
        return (!st.isEmpty());
    }

    public void pushLeft(TreeNode root){
        while(root != null){
            st.push(root);
            root = root.left;
	}
    }
}
