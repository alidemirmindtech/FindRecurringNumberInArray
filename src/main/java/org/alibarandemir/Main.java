package org.alibarandemir;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        int[] arr= {1,2,4,1,4,5};
        Map<Integer, Integer> numberMap = new HashMap<>();

        for (int number : arr) {
            if (numberMap.containsKey(number)) {
                numberMap.put(number, numberMap.get(number) + 1);
            } else {
                numberMap.put(number, 1);
            }
        }
        for (Map.Entry<Integer, Integer> entry : numberMap.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " sayısı " + entry.getValue() + " kez tekrar eder");
            }
        }
    }
}
