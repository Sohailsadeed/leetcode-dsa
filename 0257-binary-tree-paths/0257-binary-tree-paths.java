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
    List<String> res = new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        addPath(root, "");
        return res;
    }

    private void addPath(TreeNode root, String val){
        if(root == null)
            return;
        if(root.left == null && root.right == null){
            val += root.val;
            res.add(val);
            return;
        }
        val += root.val + "->";

        addPath(root.left, val);

        addPath(root.right, val);

    }
}