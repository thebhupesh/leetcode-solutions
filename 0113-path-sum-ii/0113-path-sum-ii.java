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
    private List<List<Integer>> solve(TreeNode root, int sum, int target, List<Integer> path, List<List<Integer>> res) {
        if(root == null) return new ArrayList<>();

        sum += root.val;
        path.add(root.val);

        if(root.left == null && root.right == null && sum == target) res.add(new ArrayList<>(path));

        solve(root.left,sum,target,path,res);
        solve(root.right,sum,target,path,res);
        path.remove(path.size()-1);

        return res;
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();

        return solve(root,0,targetSum,new ArrayList<>(),res);
    }
}