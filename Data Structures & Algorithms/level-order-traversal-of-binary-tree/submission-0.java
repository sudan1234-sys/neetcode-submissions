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
        Queue<TreeNode> queue = new ArrayDeque<>();
        if(root==null) return new ArrayList<>();
        queue.offer(root);
        TreeNode dummy = new TreeNode(2001);
        queue.offer(dummy);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        while(!queue.isEmpty()){
              TreeNode node = queue.poll();
              if(node.val!=2001){
                list.add(node.val);
                if(node.left!=null) queue.offer(node.left);
                if(node.right!=null) queue.offer(node.right);
              }
              else {
                if(list.isEmpty()) break;
                ans.add(list);
                list = new ArrayList<>();
                queue.offer(dummy);
              }
              
        }
        return ans;
    }
}
