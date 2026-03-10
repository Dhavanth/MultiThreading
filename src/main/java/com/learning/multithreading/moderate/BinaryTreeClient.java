package com.learning.multithreading.moderate;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class BinaryTreeClient {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        root.left.left.left = new Node(8);
        root.left.left.right = new Node(9);
        root.left.right.left = new Node(10);
        root.left.right.right = new Node(11);
        root.right.left.left = new Node(12);
        root.right.left.right = new Node(13);
        root.right.right.left = new Node(14);
        root.right.right.right = new Node(15);
        root.left.left.left.left = new Node(16);
        root.left.left.left.right = new Node(17);
        root.left.left.right.left = new Node(18);
        root.left.left.right.right = new Node(19);
        ExecutorService executorService = Executors.newFixedThreadPool(9);
        long start = System.currentTimeMillis();
        BinaryTreeSizeCalculator treeSizeCalculator = new BinaryTreeSizeCalculator(root, executorService);
        Future<Integer> treeSize = executorService.submit(treeSizeCalculator);
        System.out.println("Tree Size: " + treeSize.get());
        System.out.println("Tree Size Calculation Time: " + (System.currentTimeMillis() - start) + " ms");
        System.out.println("Done");
        executorService.shutdown();

    }
}
