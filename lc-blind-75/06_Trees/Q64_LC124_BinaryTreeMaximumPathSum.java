/*
-------------------------------------------------------
Problem ID   : LC124
Title        : Binary Tree Maximum Path Sum
Topic        : Trees
Pattern      : Post-order DFS, Tree DP
Difficulty   : Hard

Problem Summary:
A path is any sequence of nodes connected by edges.
The path does NOT need to pass through the root.

Return the maximum path sum.

Example:

         -10
         /  \
        9    20
            /  \
           15   7

Output : 42

Path:
15 -> 20 -> 7

-------------------------------------------------------

Approach 1 : Brute Force

Find every possible path.

Time  : Exponential
Space : O(h)

(Not practical)

-------------------------------------------------------

Approach 2 : Post-order DFS (Optimal)

For every node:

Gain from left subtree
Gain from right subtree

Ignore negative gains.

Current Path

leftGain + node + rightGain

Update global maximum.

Return

node + max(leftGain,rightGain)

Time  : O(n)

Space : O(h)

-------------------------------------------------------
*/

public class Q64_LC124_BinaryTreeMaximumPathSum {

    /*
    -------------------------------------------------------
    Tree Node
    -------------------------------------------------------
    */

    static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){
            this.val = val;
        }
    }

    /*
    -------------------------------------------------------
    Global Maximum
    -------------------------------------------------------
    */

    static int maxSum;

    /*
    -------------------------------------------------------
    Optimal DFS
    -------------------------------------------------------
    */

    public static int maxPathSum(TreeNode root){

        maxSum = Integer.MIN_VALUE;

        dfs(root);

        return maxSum;
    }

    private static int dfs(TreeNode root){

        if(root == null)
            return 0;

        int leftGain = Math.max(0, dfs(root.left));

        int rightGain = Math.max(0, dfs(root.right));

        int currentPath =
                root.val + leftGain + rightGain;

        maxSum = Math.max(maxSum, currentPath);

        return root.val + Math.max(leftGain, rightGain);
    }

    /*
    -------------------------------------------------------
    Driver
    -------------------------------------------------------
    */

    public static void main(String[] args){

        /*
                 -10
                 /  \
                9   20
                   / \
                  15  7

        Answer = 42
        */

        TreeNode root = new TreeNode(-10);

        root.left = new TreeNode(9);

        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);

        root.right.right = new TreeNode(7);

        System.out.println(
                "Maximum Path Sum : "
                + maxPathSum(root)
        );
    }
}