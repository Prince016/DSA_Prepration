package BitManipulation;

public class SwapTwoNumbers {

    public static void swapXOR(int[] arr) {
        arr[0] = arr[0] ^ arr[1];

        arr[1] = arr[0] ^ arr[1];

        arr[0] = arr[0] ^ arr[1];
    }

    public static void main(String[] args) {

        int[] nums = {5, 10};
        swapXOR(nums);
        System.out.println("a = " + nums[0] + ", b = " + nums[1]);
    }
}
