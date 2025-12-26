package BinarySearch.Easy;

public class FirstAndLastPostionArray {

    public static int binarySearch(int[] arr, int k, boolean isSearchFromLeft) {
        int low = 0, high = arr.length - 1;
        int ans = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] > k) {
                high = mid - 1;
            } else if (arr[mid] < k) {
                low = mid + 1;
            } else {
                ans = mid;
                if (isSearchFromLeft) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
        }
        return ans;
    }


    public static int[] searchRange(int[] nums, int target) {

        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false);

        return new int[]{left, right};

    }


    public static void main(String[] args) {
        int[] a = {5, 7, 7, 8, 8, 10};
        int k = 8;
        int[] resArr = searchRange(a, k);

        for (int res : resArr) {
            System.out.print(res + ",");
        }

    }
}
