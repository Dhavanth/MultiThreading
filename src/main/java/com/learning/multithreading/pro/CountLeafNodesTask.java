package com.learning.multithreading.pro;

import java.util.concurrent.RecursiveTask;

public class CountLeafNodesTask extends RecursiveTask<Integer> {
    ProTreeNode root;
    public CountLeafNodesTask(ProTreeNode root) {
        this.root = root;
    }
    @Override
    public Integer compute() {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        CountLeafNodesTask leftTask = new CountLeafNodesTask(root.left);
        CountLeafNodesTask rightTask = new CountLeafNodesTask(root.right);
        leftTask.fork();
        int rightLeaves = rightTask.compute();
        int leftLeaves = leftTask.join();
        return leftLeaves + rightLeaves;
    }
}
