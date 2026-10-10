package arrays_folder.Medium;

import java.util.*;

public class Array_3Sum {

//    ----> better solutionn <-----------

	public List<List<Integer>> threeSum1(int[] nums) {

		int n = nums.length;
		if (n < 3)
			return new ArrayList<>();
		Set<List<Integer>> result = new HashSet<>();
		for (int first = 0; first < n - 2; first++) {
			Set<Integer> set = new HashSet<>();

			for (int second = first + 1; second < n; second++) {
				int third = -(nums[first] + nums[second]);

				if (set.contains(third)) {
					List<Integer> triplets = new ArrayList<>(Arrays.asList(nums[first], nums[second], third));
					Collections.sort(triplets);
					result.add(triplets);
				}
				set.add(nums[second]);
			}
		}
		return new ArrayList<>(result);
	}

//    ----> optimal solutionn <-----------
	public List<List<Integer>> threeSum(int[] nums) {
		int n = nums.length;
		Arrays.sort(nums);
		List<List<Integer>> ans = new ArrayList<>();

		for (int i = 0; i < n; i++) {

			if (i > 0 && nums[i] == nums[i - 1])
				continue;

			int j = i + 1;
			int k = n - 1;

			while (j < k) {
				int sum = nums[i] + nums[j] + nums[k];
				if (sum < 0) {
					j++;
				} else if (sum > 0) {
					k--;
				} else {
					ans.add(Arrays.asList(nums[i], nums[j], nums[k]));
					j++;
					k--;
					while (j < k && nums[j] == nums[j - 1])
						j++;
					while (j < k && nums[k] == nums[k + 1])
						k--;
				}
			}
		}
		return ans;
	}

	public static void main(String[] args) {
		int[] arr = { -1, 0, 1, 2, -1, -4 };
		int n = arr.length;
		Array_3Sum obj = new Array_3Sum();
		List<List<Integer>> res = obj.threeSum(arr);

		System.out.println("Optimal solution ");

		for (List<Integer> triplet : res) {
			for (int num : triplet)
				System.out.print(num + " ");
			System.out.println();
		}

		System.out.println("Better solution ");
		List<List<Integer>> res2 = obj.threeSum1(arr);

		for (List<Integer> triplet : res2) {
			for (int num : triplet)
				System.out.print(num + " ");
			System.out.println();
		}
	}
}
