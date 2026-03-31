package Greedy_Algorithm.Easy;

import java.util.Arrays;


public class Fractional_Knapsack {


    static class Items {
        int value;
        int weight;
        double ratio;


        Items(int val, int wt) {
            this.value = val;
            this.weight = wt;
            this.ratio = (double) val / wt;
        }

    }


    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        // code here
        int n = val.length;
        Items[] items = new Items[n];

        for (int i = 0; i < n; i++) {
            items[i] = new Items(val[i], wt[i]);
        }


        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double finalValue = 0.0;

        for (int i = 0; i < n; i++) {
            if (items[i].weight <= capacity) {
                capacity -= items[i].weight;
                finalValue += items[i].value;
            } else {
                finalValue += items[i].ratio * capacity;
                break;
            }
        }
        return finalValue;
    }

    public static void main(String[] args) {

        Fractional_Knapsack obj = new Fractional_Knapsack();

        int[] val = {60, 100, 120};
        int[] wt = {10, 20, 30};
        int capacity = 50;

        System.out.println("Result -> " + obj.fractionalKnapsack(val, wt, capacity));
    }
}
