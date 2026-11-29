/*
-------------------------------------------------------
Problem ID   : LC102
Title        : Binary Tree Level Order Traversal
Topic        : Trees
Pattern      : BFS, Queue
Difficulty   : Medium

Problem Summary:
Given the root of a binary tree,
return the level order traversal of its nodes'
values (i.e., from left to right, level by level).

Example:

        3
       / \
      9   20
         /  \
        15   7

Output:
[
 [3],
 [9,20],
 [15,7]
]

-------------------------------------------------------

Approach 1 : DFS (Level Tracking)

Use recursion and track the current level.

Time  : O(n)
Space : O(n)

-------------------------------------------------------

Approach 2 : BFS (Optimal)

Traverse one level at a time using a queue.

Time  : O(n)
Space : O(n)

-------------------------------------------------------
*/

import java.util.*;

public class Q61_LC102_BinaryTreeLevelOrderTraversal {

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
    Approach 1 : DFS
    -------------------------------------------------------
    */

    public static List<List<Integer>> levelOrderDFS(TreeNode root){

        List<List<Integer>> result = new ArrayList<>();

        dfs(root, 0, result);

        return result;
    }

    private static void dfs(TreeNode node,
                            int level,
                            List<List<Integer>> result){

        if(node == null)
            return;

        if(result.size() == level){
            result.add(new ArrayList<>());
        }

        result.get(level).add(node.val);

        dfs(node.left, level + 1, result);
        dfs(node.right, level + 1, result);
    }

    /*
    -------------------------------------------------------
    Approach 2 : BFS (Optimal)
    -------------------------------------------------------
    */

    public static List<List<Integer>> levelOrderBFS(TreeNode root){

        List<List<Integer>> result = new ArrayList<>();

        if(root == null)
            return result;

        Queue<TreeNode> queue = new LinkedList<>();

        queue.offer(root);

        while(!queue.isEmpty()){

            int size = queue.size();

            List<Integer> level = new ArrayList<>();

            for(int i = 0; i < size; i++){

                TreeNode current = queue.poll();

                level.add(current.val);

                if(current.left != null)
                    queue.offer(current.left);

                if(current.right != null)
                    queue.offer(current.right);
            }

            result.add(level);
        }

        return result;
    }

    /*
    -------------------------------------------------------
    Driver
    -------------------------------------------------------
    */

    public static void main(String[] args){

        /*
                 3
                / \
               9   20
                  /  \
                 15   7
        */

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);

        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);

        root.right.right = new TreeNode(7);

        System.out.println("DFS : " + levelOrderDFS(root));

        System.out.println("BFS : " + levelOrderBFS(root));
    }
}