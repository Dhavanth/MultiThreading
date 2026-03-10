package com.learning.multithreading.advanced;

import java.util.concurrent.RecursiveTask;

public class TreeSizeForkTask extends RecursiveTask<Integer> {
    TreeNode root;

    public TreeSizeForkTask(TreeNode root) {
        this.root = root;
    }

    @Override
    public Integer compute() {
        if(root == null) {
            return 0;
        }
        TreeSizeForkTask leftTask = new TreeSizeForkTask(root.left);
        TreeSizeForkTask rightTask = new TreeSizeForkTask(root.right);

        leftTask.fork();

        int rightSize = rightTask.compute();
        int leftSize = leftTask.join();

        return leftSize + rightSize + 1;
    }
}
