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
    Map<Integer, Integer> map = new HashMap<>();
    int idx = 0;

    public TreeNode helper(int[] preorder, int start, int end) {
        if (start > end)
            return null;

        int value = preorder[idx++];

        TreeNode node = new TreeNode(value);

        int id = map.get(value);

        node.left = helper(preorder, start, id - 1);
        node.right = helper(preorder, id + 1, end);

        return node;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return helper(preorder, 0, preorder.length - 1);
    }
}
