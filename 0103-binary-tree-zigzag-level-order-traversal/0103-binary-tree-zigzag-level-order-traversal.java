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
        List<List<Integer>> res = new ArrayList<>();
        if(root == null)
            return res;
        Deque<TreeNode> q = new ArrayDeque<>();
        List<Integer> temp = new ArrayList<>();
        TreeNode ele = null;
        boolean isLeft = true;
        q.addLast(root);
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                if(isLeft){
                ele = q.removeLast();
                if(ele.left != null)
                    q.addFirst(ele.left);
                if(ele.right != null)
                    q.addFirst(ele.right);
                }
                else{
                ele = q.removeFirst();
            
                if(ele.right != null)
                    q.addLast(ele.right);
                if(ele.left != null)
                    q.addLast(ele.left);
                    
                }
                temp.add(ele.val);    
            }
            res.add(new ArrayList<>(temp));
            isLeft = !isLeft;
            temp.clear();
        }
        return res;
    }
}