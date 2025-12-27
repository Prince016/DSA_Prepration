package Strings.Medium;

import java.util.*;

public class Sort_Characters_By_Frequency {


    public String frequencySort(String s) {
        StringBuilder ans = new StringBuilder();
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        pq.addAll(map.entrySet());

        while (!pq.isEmpty()) {
            Map.Entry<Character, Integer> val = pq.poll();
            for (int i = 0; i < val.getValue(); i++) {
                ans.append(val.getKey());
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Sort_Characters_By_Frequency obj = new Sort_Characters_By_Frequency();
        String s = "tree";

        System.out.println("Result -> " + obj.frequencySort(s));
    }

}
