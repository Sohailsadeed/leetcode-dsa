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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Deque<TreeNode> queue = new ArrayDeque<>();

        List<List<Integer>> res = new ArrayList<>();
        if(root != null)
            queue.addFirst(root);

        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> level = new ArrayList<>();

            for(int i = 0; i < size; i++){
                TreeNode node = queue.removeLast();
                level.add(node.val);

                if(node.left != null)
                    queue.addFirst(node.left);
                if(node.right != null)
                    queue.addFirst(node.right);
            }

            res.add(level);
        }

        return res;
    }
}