package Heaps;

import java.util.TreeMap;

public class Hand_of_Straights {

    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if (n % groupSize != 0) return false;

        TreeMap<Integer, Integer> freq = new TreeMap<>();

        for (int card : hand) {
            freq.put(card, freq.getOrDefault(card, 0) + 1);
        }

        for (int card : freq.keySet()) {
            int count = freq.get(card);

            if (count > 0) {
                for (int i = 0; i < groupSize; i++) {
                    if (freq.getOrDefault(card + i, 0) < count) return false;
                    freq.put(card + i, freq.get(card + i) - count);
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Hand_of_Straights obj = new Hand_of_Straights();

        int[] hand1 = {1, 2, 3, 6, 2, 3, 4, 7, 8};
        int groupSize1 = 3;
        System.out.println(obj.isNStraightHand(hand1, groupSize1)); // true

        int[] hand2 = {1, 2, 3, 4, 5};
        int groupSize2 = 4;
        System.out.println(obj.isNStraightHand(hand2, groupSize2)); // false
    }
}
