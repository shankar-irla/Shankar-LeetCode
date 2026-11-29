/*
-------------------------------------------------------
Problem ID   : LC230
Title        : Kth Smallest Element in a BST
Topic        : Trees
Pattern      : Inorder Traversal
Difficulty   : Medium

Problem Summary:
Given the root of a Binary Search Tree and an integer k,
return the kth smallest value in the tree.

Example:

        5
       / \
      3   6
     / \
    2   4
   /
  1

k = 3

Output:
3

-------------------------------------------------------

Approach 1 : Recursive Inorder

BST inorder traversal visits nodes
in ascending order.

Count visited nodes.

Time  : O(n)
Space : O(h)

-------------------------------------------------------

Appro-------

Approach 2 : Iterative Inorder (Optimal)

Use an explicit stack to simulate recursion.

Time  : O(n)
Space : O(h)

-------------------------------------------------------
*/

import java.util.*;

public class Q63_LC230_KthSmallestElementInBST {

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
    Approach 1 : Recursive Inorder
    -------------------------------------------------------
    */

    static int count;
    static int answer;

    public static int kthSmallestRecursive(TreeNode root, int k){

        count = 0;
        answer = -1;

        inorder(root, k);

        return answer;
    }

    private static void inorder(TreeNode root, int k){

        if(root == null)
            return;

        inorder(root.left, k);

        count++;

        if(count == k){

            answer = root.val;
            return;
        }

        inorder(root.right, k);
    }

    /*
    -------------------------------------------------------
    Approach 2 : Iterative Inorder
    -------------------------------------------------------
    */

    public static int kthSmallestIterative(TreeNode root, int k){

        Stack<TreeNode> stack = new Stack<>();

        TreeNode current = root;

        while(current != null || !stack.isEmpty()){

            while(current != null){

                stack.push(current);
                current = current.left;
            }

            current = stack.pop();

            k--;

            if(k == 0)
                return current.val;

            current = current.right;
        }

        return -1;
    }

    /*
    -------------------------------------------------------
    Driver
    -------------------------------------------------------
    */

    public static void main(String[] args){

        /*
                 5
                / \
               3   6
              / \
             2   4
            /
           1
        */

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.left.left.left = new TreeNode(1);

        int k = 3;

        System.out.println(
                "Recursive : "
                + kthSmallestRecursive(root, k)
        );

        System.out.println(
                "Iterative : "
                + kthSmallestIterative(root, k)
        );
    }
}