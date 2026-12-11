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

        queue.offer(new Pair<>(root,1));

        while(!queue.isEmpty()) {
            int cnt = queue.size();
            int first = 0;
            int last = 0;

            while(cnt > 0) {
                Pair<TreeNode,Integer> curr = queue.poll();
                TreeNode node = curr.getKey();
                int pos = curr.getValue();
                int childPos = (pos-1)*2+1;

                if(first == 0) first = pos;

                if(node.left != null) queue.offer(new Pair<>(node.left,childPos));
                if(node.right != null) queue.offer(new Pair<>(node.right,childPos+1));
                
                cnt--;
                last = pos;
            }

            res = Math.max(res,last-first+1);
        }

        return res;
    }
}