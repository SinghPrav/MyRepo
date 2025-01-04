package Prepration.codepractise.string;

import java.util.*;

public class ReArrangeStringTwoAdjcentNotSame {
    public static void main(String[] args) {
        String s = "aabbcc";
        String result = rearrangeString(s);
        if (result.isEmpty()) {
            System.out.println("Not possible to rearrange");
        } else {
            System.out.println("Rearranged string: " + result);
        }
    }
    public static String rearrangeString(String s) {
        // Step 1: Count the frequency of each character
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Step 2: Check if any character's frequency is greater than (n + 1) / 2
        int n = s.length();
        for (int freq : frequencyMap.values()) {
            if (freq > (n + 1) / 2) {
                return ""; // Not possible to rearrange
            }
        }

        // Step 3: Add all characters to a max heap based on their frequency
        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> frequencyMap.get(b) - frequencyMap.get(a));
        maxHeap.addAll(frequencyMap.keySet());

        // Step 4: Build the result string
        StringBuilder result = new StringBuilder();
        while (maxHeap.size() > 1) {
            char current = maxHeap.poll();
            char next = maxHeap.poll();

            // Append the current character
            result.append(current);
            result.append(next);

            // Decrease the frequency and add back to the heap if still more left
            frequencyMap.put(current, frequencyMap.get(current) - 1);
            frequencyMap.put(next, frequencyMap.get(next) - 1);

            if (frequencyMap.get(current) > 0) {
                maxHeap.offer(current);
            }
            if (frequencyMap.get(next) > 0) {
                maxHeap.offer(next);
            }
        }

        // If there's one character left, check if it can be placed
        if (!maxHeap.isEmpty()) {
            char last = maxHeap.poll();
            if (frequencyMap.get(last) > 1) {
                return ""; // Not possible to rearrange
            }
            result.append(last);
        }

        return result.toString();
    }


}

