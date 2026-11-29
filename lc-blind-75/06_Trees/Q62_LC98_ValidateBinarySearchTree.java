/*
-------------------------------------------------------
Problem ID   : LC98
Title        : Validate Binary Search Tree
Topic        : Trees
Pattern      : DFS, BST
Difficulty   : Medium

Problem Summary:
Given the root of a binary tree,
determine if it is a valid Binary Search Tree (BST).

A valid BST satisfies:
1. Left subtree contains only nodes smaller than root.
2. Right subtree contains only nodes greater than root.
3. Both left and right subtrees are also BSTs.

Example:

        2
       / \
      1   3

Output:
true

-------------------------------------------------------

Approach 1 : Inorder Traversal

A valid BST's inorder traversal
must be strictly increasing.

Time  : O(n)
Space : O(h)

-------------------------------------------------------

Approach 2 : DFS with Min/Max Bounds (Optimal)

Each node must lie within a valid range.

Left child:
(min, root)

Right child:
(root, max)

Time  : O(n)
Space : O(h)

-------------------------------------------------------
*/

import java.util.*;

public class Q62_LC98_ValidateBinarySearchTree {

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
    Approach 1 : Inorder Traversal
    -------------------------------------------------------
    */

    static Long previous = null;

    public static boolean isValidBSTInorder(TreeNode root){

        previous = null;

        return inorder(root);
    }

    private static boolean inorder(TreeNode root){

        if(root == null)
            return true;

        if(!inorder(root.left))
            return false;

        if(previous != null && root.val <= previous)
            return false;

        previous = (long) root.val;

        return inorder(root.right);
    }

    /*
    -------------------------------------------------------
    Approach 2 : Min/Max Bounds (Optimal)
    -------------------------------------------------------
    */

    public static boolean isValidBST(TreeNode root){

        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode root,
                                    long min,
                                    long max){

        if(root == null)
            return true;

        if(root.val <= min || root.val >= max)
            return false;

        return validate(root.left, min, root.val)
                &&
               validate(root.right, root.val, max);
    }

    /*
    -------------------------------------------------------
    Driver
    -------------------------------------------------------
    */

    public static void main(String[] args){

        /*
                 2
                / \
               1   3
        */

        TreeNode root = new TreeNode(2);

        root.left = new TreeNode(1);
        root.right = new TreeNode(3);

        System.out.println(
                "Inorder : " + isValidBSTInorder(root)
        );

        System.out.println(
                "Bounds  : " + isValidBST(root)
        );
    }
}