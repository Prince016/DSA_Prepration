package BinarySearch.Medium;


import java.util.Arrays;

public class Koko_Eating_Bananas {

    public int calculateHours(int[] arr, int speed) {
        long totalHr = 0;
        for (int num : arr) {
            totalHr += (long) Math.ceil((double) num / speed);
        }
        return (int)totalHr;
    }

    public int minEatingSpeed(int[] piles, int h) {

        int maxPile = Arrays.stream(piles).max().getAsInt();
        int low = 1, high = maxPile;
        int ans = maxPile;

        while (low <= high) {
            int mid = (low + high) / 2;
            int totalHrs = calculateHours(piles, mid);

            if (totalHrs <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Koko_Eating_Bananas obj = new Koko_Eating_Bananas();

        int piles[] = {3, 6, 7, 11};
        int h = 8;
        System.out.println("Result -> " + obj.minEatingSpeed(piles, h));
    }

}
