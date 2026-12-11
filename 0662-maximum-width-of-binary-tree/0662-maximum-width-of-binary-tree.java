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
    public int widthOfBinaryTree(TreeNode root) {
        ArrayDeque<Pair<TreeNode,Integer>> queue = new ArrayDeque<>();
        int res = 0;

        queue.offer(new Pair<>(root,0));

        while(!queue.isEmpty()) {
            int cnt = queue.size();
            int first = queue.peek().getValue();
            int last = 0;

            while(cnt > 0) {
                Pair<TreeNode,Integer> curr = queue.poll();
                TreeNode node = curr.getKey();
                int pos = curr.getValue()-first;

                if(node.left != null) queue.offer(new Pair<>(node.left,pos*2));
                if(node.right != null) queue.offer(new Pair<>(node.right,(pos*2)+1));
                
                cnt--;
                last = pos;
            }

            res = Math.max(res,last+1);
        }

        return res;
    }
}