package BinarySearch.Medium;

public class Minimum_Number_of_Days_to_Make_m_Bouquets {

    public boolean isPossible(int[] bloomDay, int day, int m, int k) {
        int count = 0, no_of_bouquets = 0;

        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= day) {
                count++;
            } else {
                no_of_bouquets += (count / k);
                count = 0;
            }
        }
        no_of_bouquets += count / k;
        return no_of_bouquets >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        long required = (long) m * k;
        if (required > n) return -1;

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int num : bloomDay) {
            low = Math.min(low, num);
            high = Math.max(high, num);
        }
        int result = -1;
        while (low <= high) {
            int mid = (low + high) / 2;

            if (isPossible(bloomDay, mid, m, k)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Minimum_Number_of_Days_to_Make_m_Bouquets obj = new Minimum_Number_of_Days_to_Make_m_Bouquets();

        int[] arr = {1, 10, 3, 10, 2};
        int m = 3, k = 1;
        System.out.println("Result -> " + obj.minDays(arr, m, k));

    }
}
