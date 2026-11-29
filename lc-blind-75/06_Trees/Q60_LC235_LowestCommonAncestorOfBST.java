/*
-------------------------------------------------------
Problem ID   : LC235
Title        : Lowest Common Ancestor of a BST
Topic        : Trees
Pattern      : BST
Difficulty   : Medium



Problem Summary:
Given a Binary Search Tree (BST), find the Lowest
Common Ancestor (LCA) of two given nodes.

The LCA is the lowest node that has both p and q
as descendants (a node can be a descendant of itself).

Example:

                6
              /   \
             2     8
            / \   / \
           0   4 7   9
              / \
             3   5

p = 2
q = 8

Output = 6

-------------------------------------------------------

Approach 1 : Recursive (BST Property)

If both nodes are smaller,
move left.

If both nodes are greater,
move right.

Otherwise,
current node is LCA.

Time  : O(h)
Space : O(h)

-------------------------------------------------------

Approach 2 : Iterative (Optimal)

Same logic without recursion.

Time  : O(h)
Space : O(1)

-------------------------------------------------------
*/

public class Q60_LC235_LowestCommonAncestorOfBST {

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
    Approach 1 : Recursive
    -------------------------------------------------------
    */

    public static TreeNode lowestCommonAncestorDFS(
            TreeNode root,
            TreeNode p,
            TreeNode q){

        if(root == null)
            return null;

        if(p.val < root.val && q.val < root.val)
            return lowestCommonAncestorDFS(root.left, p, q);

        if(p.val > root.val && q.val > root.val)
            return lowestCommonAncestorDFS(root.right, p, q);

        return root;
    }

    /*
    -------------------------------------------------------
    Approach 2 : Iterative
    -------------------------------------------------------
    */

    public static TreeNode lowestCommonAncestorIterative(
            TreeNode root,
            TreeNode p,
            TreeNode q){

        while(root != null){

            if(p.val < root.val && q.val < root.val){
                root = root.left;
            }
            else if(p.val > root.val && q.val > root.val){
                root = root.right;
            }
            else{
                return root;
            }
        }

        return null;
    }

    /*
    -------------------------------------------------------
    Driver
    -------------------------------------------------------
    */

    public static void main(String[] args){

        /*
                    6
                  /   \
                 2     8
                / \   / \
               0   4 7   9
                  / \
                 3   5
        */

        TreeNode root = new TreeNode(6);

        root.left = new TreeNode(2);
        root.right = new TreeNode(8);

        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);

        TreeNode p = root.left;      // 2
        TreeNode q = root.right;     // 8

        System.out.println(
                "Recursive LCA : "
                + lowestCommonAncestorDFS(root, p, q).val
        );

        System.out.println(
                "Iterative LCA : "
                + lowestCommonAncestorIterative(root, p, q).val
        );
    }
}