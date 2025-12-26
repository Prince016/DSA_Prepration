package BinarySearch.Easy;

public class BinarySearchQues {

    public static int binarySearch(int[] nums, int low, int high, int k) {

        if (low > high) return -1;

        int mid = (high + low) / 2;

        if (nums[mid] == k) return mid;

        if (k > nums[mid]) return binarySearch(nums, mid + 1, high, k);
        else return binarySearch(nums, low, mid - 1, k);

    }

    public static int search(int[] nums, int target) {

        return binarySearch(nums, 0, nums.length - 1, target);

    }

    public static void main(String[] args) {

        int[] a = {-1, 0, 3, 5, 9, 12};
        int k = 9;
        System.out.println("result -> " + search(a, k));
    }
}
