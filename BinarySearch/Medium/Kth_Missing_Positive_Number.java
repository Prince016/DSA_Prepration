package BinarySearch.Medium;

public class Kth_Missing_Positive_Number {

    //    -------> Brute Force  TC - O(n) SC - O(1)<----
    public int findKthPositive_BF(int[] arr, int k) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] <= k) {
                k++;
            } else {
                break;
            }
        }
        return k;
    }

    //    -------> Optimal  <----
    public int findKthPositive(int[] arr, int k) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int missing = arr[mid] - (mid + 1);

            if (missing < k) low = mid + 1;
            else high = mid - 1;
        }
        return low + k;
    }

    public static void main(String[] args) {
        Kth_Missing_Positive_Number obj = new Kth_Missing_Positive_Number();

        int[] arr = {2, 3, 4, 7, 11};
        int k = 5;
        System.out.println("Result --> " + obj.findKthPositive_BF(arr, k));
        System.out.println("Result --> " + obj.findKthPositive(arr, k));
    }
}
