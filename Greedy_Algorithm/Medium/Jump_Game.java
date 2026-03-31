package Greedy_Algorithm.Medium;

public class Jump_Game {

    public boolean canJump(int[] nums) {
        int n = nums.length;
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (i > max) return false;
            max = Math.max(max, i + nums[i]);

        }
        return true;
    }

    public static void main(String[] args) {
        Jump_Game obj = new Jump_Game();

        int[] nums = {2, 3, 1, 1, 4};
        System.out.println("Result -> " + obj.canJump(nums));
    }
}
