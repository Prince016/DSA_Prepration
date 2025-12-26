package BinarySearch.Easy;

public class SearchInsert {

    public static int searchInsert(int[] nums, int target) {

        int low = 0, high = nums.length - 1;
        int ans = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] == target) return mid;

            if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }


    public static void main(String[] args) {

        int[] a = {1, 3, 5, 6};
        int target = 7;

        ;

        System.out.println("result -> " + searchInsert(a, target));

    }
}
