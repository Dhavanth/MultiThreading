package com.learning.multithreading.pro;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ForkJoinTask;

public class WordCountClient {
    public static void main(String[] args) {

        List<String> words = Arrays.asList(
            "apple", "banana", "apple", "orange", "banana", "apple", "kiwi", "orange"
        );

        ForkJoinTask<Map<String, Integer>> wordCountTask = new WordCountParallelTask(words, 0, words.size());
        Map<String, Integer> wordCountResult = wordCountTask.invoke();
        System.out.println("Word Count Result: " + wordCountResult);
    }
}
