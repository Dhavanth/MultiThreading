package com.learning.multithreading.pro;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RecursiveTask;

public class WordCountParallelTask extends RecursiveTask<Map<String, Integer>> {

    private List<String> words;
    private int start;
    private int end;
    private static final int THRESHOLD = 2;

    public WordCountParallelTask(List<String> words, int start, int end) {
        this.words = words;
        this.start = start;
        this.end = end;
    }

    @Override
    public Map<String, Integer> compute() {
        if (end - start <= THRESHOLD) {
            Map<String, Integer> wordMap = new HashMap<>();
            for (int i = start; i < end; i++) {
                String word = words.get(i);
                wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
            }
            return wordMap;
        } else {
            int mid = (start + end) / 2;
            WordCountParallelTask leftTask = new WordCountParallelTask(words, start, mid);
            WordCountParallelTask rightTask = new WordCountParallelTask(words, mid, end);

            leftTask.fork();
            Map<String, Integer> rightResult = rightTask.compute();
            Map<String, Integer> leftResult = leftTask.join();

            return merge(leftResult, rightResult);
        }
    }

    private Map<String, Integer> merge(Map<String, Integer> m1, Map<String, Integer> m2) {

        Map<String, Integer> result = new HashMap<>(m1);
        for (Map.Entry<String, Integer> e : m2.entrySet()) {
            result.merge(e.getKey(), e.getValue(), Integer::sum);
        }
        return result;
    }
}
