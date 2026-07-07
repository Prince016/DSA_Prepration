package arrays_folder.Medium;

public class Container_With_Most_Water {

	public int maxArea(int[] height) {
		int n = height.length;
		int res = 0;
		int l = 0;
		int r = n - 1;
		while (l < r) {
			int area = (r - l) * Math.min(height[l], height[r]);
			res = Math.max(res, area);
			if (height[l] <= height[r]) {
				l++;
			} else {
				r--;
			}
		}
		return res;
	}

	public static void main(String[] args) {
		Container_With_Most_Water obj = new Container_With_Most_Water();
		int arr[] = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

		System.out.println("Result --> " + obj.maxArea(arr));
	}
}
