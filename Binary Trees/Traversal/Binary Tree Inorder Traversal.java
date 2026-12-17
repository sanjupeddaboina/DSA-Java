class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;
        traverse(root,list);
        return list;
    }
  
    public void traverse(TreeNode root, List<Integer> list){  
       if(root.left != null){
        traverse(root.left, list);
       }
      
       list.add(root.val);
      
       if(root.right != null){
        traverse(root.right, list);
       }
    }
}
