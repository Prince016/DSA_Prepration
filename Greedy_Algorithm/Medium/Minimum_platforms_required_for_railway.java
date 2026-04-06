package Greedy_Algorithm.Medium;

import java.util.Arrays;

public class Minimum_platforms_required_for_railway {

    public int minPlatform(int arr[], int dep[]) {
        int n = arr.length;
        Arrays.sort(arr);
        Arrays.sort(dep);

        int count = 0, maxCount = 0;
        int i = 0, j = 0;
        while (i < n && j < n) {
            if (arr[i] <= dep[j]) {
                count++;
                i++;
            } else {
                count--;
                j++;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }

    public static void main(String[] args) {
        Minimum_platforms_required_for_railway obj = new Minimum_platforms_required_for_railway();

        int[] arr = {900, 945, 955, 1100, 1500, 1800};
        int[] dep = {920, 1200, 1130, 1150, 1900, 2000};
        int n = arr.length;

        System.out.println("Minimum number of Platforms required ->" +
                obj.minPlatform(arr, dep));
    }
}
