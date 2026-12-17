class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;
        traverse(root,list);
        return list;
    }
  
    public void traverse(TreeNode root, List<Integer> list){
       list.add(root.val);
       if(root.left != null){
        traverse(root.left, list);
       }
       if(root.right != null){
        traverse(root.right, list);
       }
    }
}
