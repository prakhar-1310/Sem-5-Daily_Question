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
    public int longestUnivaluePath(TreeNode root) {
        if(root==null)return 0;
        max=0;
        helper(root);
        return max;
    }

    int max;

    public Pair helper(TreeNode root){
        if(root.left==null && root.right==null){
            return new Pair(1, root.val);
        }
        Pair left= new Pair(0,0);
        Pair right= new Pair(0,0);
        if(root.left!=null){
            left = helper(root.left);
        }

        if(root.right!=null){
            right = helper(root.right);
        }
        int l=0;
        int r=0;
        if(root.val == left.val){
            l=left.cnt;
        }
        if(root.val == right.val){
            r=right.cnt;
        }
        max = Math.max(max,l+r);
        return new Pair(Math.max(l, r)+1, root.val);
        
    }

    public class Pair{
        int cnt;
        int val;

        public Pair(int cnt, int val){
            this.cnt = cnt;
            this.val = val;
        }
    }
}