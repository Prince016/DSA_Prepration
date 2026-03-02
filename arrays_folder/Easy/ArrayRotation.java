package arrays_folder.Easy;

public class ArrayRotation {

//    static public void rotate(int[] nums, int k) {
//
//        for (int num : nums) {
//            System.out.print(num + " ");
//        }
//        System.out.println();
//        int n = nums.length;
//        int i = 0, temp;
//        while (i < k) {
//            temp = nums[n - 1];
//            for (int j = n - 2; j >= 0; j--) {
//                nums[j + 1] = nums[j];
//            }
//            nums[0] = temp;
//            i++;
//        }
//
//        for (int num : nums) {
//            System.out.print(num + " ");
//        }
//    }

//    -------------< Optimal Solution >-----------------------

    public static void reverse(int[] nums, int s, int e) {
        while (s <= e) {
            int temp = nums[s];
            nums[s] = nums[e];
            nums[e] = temp;
            s++;
            e--;
        }
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }


    static public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;

//        --------< Right Rotation >-----------
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);

//        ---------< left Rotation >--------
//        reverse(nums, 0, k-1);
//        reverse(nums, k, n-1);
//        reverse(nums, 0, n-1);


    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        ArrayRotation.rotate(arr, 3);
    }
}





