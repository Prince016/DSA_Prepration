package Greedy_Algorithm.Medium;

public class Jump_Game_II {

    public int jump2(int[] nums) {
        int n = nums.length;
        int max = 0;
        int current = 0, jump = 0;
        for (int i = 0; i < n - 1; i++) {
            max = Math.max(max, i + nums[i]);
            if (i == current) {
                jump++;
                current = max;
            }
        }
        return jump;
    }

    public int jump(int[] nums) {
        int n = nums.length;
        int l = 0, r = 0, jump = 0;

        while (r < n - 1) {
            int max = 0;
            for (int i = l; i <= r; i++) {
                max = Math.max(max, i + nums[i]);
            }
            l = r + 1;
            r = max;
            jump++;
        }
        return jump;
    }


    public static void main(String[] args) {
        Jump_Game_II obj = new Jump_Game_II();

        int[] nums = {2, 3, 1, 1, 4};
        System.out.println("Result --> " + obj.jump(nums));
    }
}
