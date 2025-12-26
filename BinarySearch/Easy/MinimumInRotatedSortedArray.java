package BinarySearch.Easy;

public class MinimumInRotatedSortedArray {

    public static int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[low] <= nums[mid]) {
                ans = Math.min(ans, nums[low]);
                low = mid + 1;
            } else {
                ans = Math.min(ans, nums[mid]);
                high = mid - 1;
            }
        }
        return ans;
    }

    public static int findKRotation(int[] nums) {

        int low = 0, high = nums.length - 1;
        int ans = Integer.MAX_VALUE;
        int i = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[low] <= nums[high]) {
                if (nums[low] < ans) {
                    i = low;
                    ans = nums[low];
                }
                break;
            }

            if (nums[low] <= nums[mid]) {
                if (nums[low] < ans) {
                    i = low;
                    ans = nums[low];
                }
                low = mid + 1;
            } else {
                if (nums[mid] < ans) {
                    i = mid;
                    ans = nums[mid];
                }
                high = mid - 1;
            }
        }
        return i;
    }

    public static void main(String[] args) {

        int[] arr = {3, 4, 5, 1, 2};
        System.out.println("Result -> " + findMin(arr));

//        --------------------------------
        int[] arr1 = {3, 4, 5, 1, 2};
        System.out.println("Result -> " + findKRotation(arr));
    }
}
