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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            mp.put(inorder[i], i);
        }

        TreeNode root = func(preorder, inorder, 0, preorder.length-1, 0, inorder.length-1, mp);

        return root;
    }

    public TreeNode func(int[] pre, int[] in, int preS, int preE, int inS, int inE, HashMap<Integer, Integer> mp){
        if(inS>inE || preS>preE) return null;

        int rootValue = pre[preS];
        int idx = mp.get(rootValue);
        int leftSize = idx - inS;
        TreeNode root = new TreeNode(rootValue);
        root.left = func(pre,in,preS+1,preS+leftSize,inS,idx-1,mp);
        root.right = func(pre,in,preS+leftSize+1,preE,idx+1,inE,mp);

        return root;
    }
}
