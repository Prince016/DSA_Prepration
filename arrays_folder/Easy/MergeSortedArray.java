package arrays_folder.Easy;

public class MergeSortedArray {

//    simple if they allowed to add in the nums1 in the array whole sorted array
	public void merge(int[] nums1, int m, int[] nums2, int n) {
		int i = m - 1;
		int j = n - 1;
		int k = m + n - 1;

		while (j >= 0) {
			if (i >= 0 && nums1[i] > nums2[j]) {
				nums1[k--] = nums1[i--];
			} else {
				nums1[k--] = nums2[j--];
			}
		}

	}

//    if they want to be their array only to sort whole

	public void swapIfGreater(int[] arr1, int[] arr2, int ind1, int ind2) {
		if (arr1[ind1] > arr2[ind2]) {
			int temp = arr1[ind1];
			arr1[ind1] = arr2[ind2];
			arr2[ind2] = temp;
		}
	}

	public void merge2(int[] arr1, int n, int[] arr2, int m) {
		int len = n + m;
		int gap = (len / 2) + (len % 2);

		while (gap > 0) {
			int left = 0;
			int right = left + gap;

			while (right < len) {

				// Both pointers are in arr1
				if (left < n && right < n) {
					swapIfGreater(arr1, arr1, left, right);
				}

				// Left pointer is in arr1, right pointer is in arr2
				else if (left < n && right >= n) {
					swapIfGreater(arr1, arr2, left, right - n);
				}

				// Both pointers are in arr2
				else {
					swapIfGreater(arr2, arr2, left - n, right - n);
				}

				left++;
				right++;
			}

			if (gap == 1) {
				break;
			}

			gap = (gap / 2) + (gap % 2);
		}
	}

	public static void main(String[] args) {
		MergeSortedArray obj = new MergeSortedArray();
		int[] nums1 = { 1, 2, 3, 0, 0, 0 };
		int[] nums2 = { 2, 5, 6 };

//		obj.merge(nums1, 3, nums2, nums2.length);

		System.out.println("Result");
		for (int n : nums1) {
			System.out.print(n + " ");
		}

		int[] nums3 = { 1, 2, 3 };
		int[] nums4 = { 2, 5, 6 };

		obj.merge2(nums3, nums3.length, nums4, nums2.length);

		System.out.println("\nNums3");
		for (int n : nums3) {
			System.out.print(n + " ");
		}

		System.out.println("\nNums4");
		for (int n : nums4) {
			System.out.print(n + " ");
		}

	}
}
