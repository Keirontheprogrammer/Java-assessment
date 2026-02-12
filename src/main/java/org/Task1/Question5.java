package org.Task1;

import java.util.HashMap;
import java.util.Map;

public class Question5 {
    public static void main(String[] args){
        int[] list = {1,2,1,4,1,3,1,1,3,2,5};
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int num : list){
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0+1));

        }

        int maxFrequency = 0;
        int mostFrequent = list[0];

        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > maxFrequency) {
                maxFrequency = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        System.out.println("Most frequent number: " + mostFrequent);
        System.out.println("Frequency: " + maxFrequency);
    }
}
