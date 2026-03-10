package com.learning.multithreading.moderate;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

public class BinaryTreeSizeCalculator implements Callable<Integer> {
    Node node;
    ExecutorService executorService;

    public BinaryTreeSizeCalculator(Node node, ExecutorService executorService) {
        this.node = node;
        this.executorService = executorService;
    }

    @Override
    public Integer call() throws Exception {
        if (node == null) {
            return 0;
        }

        BinaryTreeSizeCalculator leftCalculator = new BinaryTreeSizeCalculator(node.left, executorService);
        BinaryTreeSizeCalculator rightCalculator = new BinaryTreeSizeCalculator(node.right, executorService);

        Integer leftSize = executorService.submit(leftCalculator).get();
        Integer rightSize = executorService.submit(rightCalculator).get();

        return leftSize + rightSize + 1;
    }

}
