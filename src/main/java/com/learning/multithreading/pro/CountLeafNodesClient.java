package com.learning.multithreading.pro;

import java.util.concurrent.ForkJoinTask;

public class CountLeafNodesClient {
    public static void main(String[] args) {

        ProTreeNode root = new ProTreeNode(1);
        root.left = new ProTreeNode(2);
        root.right = new ProTreeNode(3);
        root.left.left = new ProTreeNode(4);
        root.left.right = new ProTreeNode(5);
        root.right.left = new ProTreeNode(6);
        root.right.right = new ProTreeNode(7);
        root.left.left.left = new ProTreeNode(8);
        root.left.left.right = new ProTreeNode(9);
        root.left.right.left = new ProTreeNode(10);


        ForkJoinTask<Integer> forkJoinTask = new CountLeafNodesTask(root);
        Integer leafNodeCount = forkJoinTask.invoke();
        // join vs invoke vs compute
        // when to use which one?
        // use invoke when you want to start the task and get the result in one-step
        // use join when you have already started the task and just want to get the result
        // use compute when you are implementing the task and need to define its computation logic
        System.out.println("Leaf Node Count: " + leafNodeCount);
    }
}
