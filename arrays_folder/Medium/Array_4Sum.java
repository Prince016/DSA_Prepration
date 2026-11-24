package arrays_folder.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Array_4Sum {

//    --------> Brute force <------
	public List<List<Integer>> fourSum1(int[] nums, int target) {
		List<List<Integer>> list = new ArrayList<>();
		return list;
	}

	// --------> optimal solution <------
	public List<List<Integer>> fourSum(int[] nums, int target) {
		int n = nums.length;
		List<List<Integer>> list = new ArrayList<>();

		if (n < 4)
			return list;

		Arrays.sort(nums);

		for (int i = 0; i < n - 3; i++) {
			if (i > 0 && nums[i] == nums[i - 1])
				continue;
			for (int j = i + 1; j < n - 2; j++) {
				// skip the first j element as it is with the first element itself
				if (j > i + 1 && nums[j] == nums[j - 1])
					continue;

				int k = j + 1;
				int l = n - 1;
				while (k < l) {

					long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
					if (sum == target) {
						List<Integer> temp = new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
						list.add(temp);
						k++;
						l--;
						while (k < l && nums[k] == nums[k - 1]) {
							k++;
						}
						while (k < l && nums[l] == nums[l + 1]) {
							l--;
						}
					} else if (sum < target)
						k++;
					else
						l--;
				}
			}
		}
		return list;
	}

	public static void main(String[] args) {
		Array_4Sum obj = new Array_4Sum();
		int[] nums = { 1, 0, -1, 0, -2, 2 };
		int target = 0;

		List<List<Integer>> answer1 = obj.fourSum1(nums, target);
		List<List<Integer>> answer = obj.fourSum(nums, target);

		for (List<Integer> quadruplet : answer1) {
			System.out.println(quadruplet);
		}
		System.out.println("optimal solution");
		for (List<Integer> quadruplet : answer) {
			System.out.println(quadruplet);
		}

	}
}
