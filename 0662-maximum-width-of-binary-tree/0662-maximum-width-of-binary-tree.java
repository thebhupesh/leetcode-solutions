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
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        Map<TreeNode,Integer> map = new HashMap<>();
        int res = 0;

        queue.offer(root);
        map.put(root,1);

        while(!queue.isEmpty()) {
            int cnt = queue.size();
            int first = 0;
            int last = 0;

            while(cnt > 0) {
                TreeNode curr = queue.poll();
                int pos = map.get(curr);
                int nodeCnt = (pos-1)*2+1;

                if(first == 0) first = pos;

                if(curr.left != null) {
                    queue.offer(curr.left);
                    map.put(curr.left,nodeCnt);
                }
                if(curr.right != null) {
                    queue.offer(curr.right);
                    map.put(curr.right,nodeCnt+1);
                }   

                cnt--;

                if(cnt == 0) last = map.get(curr);
            }

            res = Math.max(res,last-first+1);
        }

        return res;
    }
}