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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if(root == null) return new ArrayList<>();
        else if(root.val == targetSum && root.left == null && root.right == null) {
            return new ArrayList<>(List.of(new ArrayList<>(List.of(root.val))));
        }
        else {
            List<List<Integer>> res = new ArrayList<>();
            for(List<Integer> list : pathSum(root.left, targetSum-root.val)) {
                List<Integer> temp = new ArrayList<>();
                temp.add(root.val);
                temp.addAll(list);
                res.add(temp);
            }
            
            for(List<Integer> list : pathSum(root.right, targetSum-root.val)) {
                List<Integer> temp = new ArrayList<>();
                temp.add(root.val);
                temp.addAll(list);
                res.add(temp);
            }

            return res;
        }
    }
}