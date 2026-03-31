package Stack_And_Queue.MonotonicStackAndQueues;

public class Trapping_Rain_Water {


    //    ==============> Brute force tc->  O(n^2) Sc -> O(1) <=============
    public int trap1(int[] height) {

        int n = height.length;
        int total = 0;
        int leftMax = 0;

        for (int i = 0; i < n; i++) {
            int rightMax = 0;

            leftMax = Math.max(leftMax, height[i]);

            for (int j = i; j < n; j++) {
                if (height[j] > rightMax) {
                    rightMax = height[j];
                }
            }

            total += Math.min(leftMax, rightMax) - height[i];
        }

        return total;
    }


    //    ==============> Optimal tc->  O(n) Sc -> O(1) <=============
    public int trap(int[] height) {
        int n = height.length;
        int leftMax = 0, rightMax = 0;
        int l = 0, r = n - 1;

        int total = 0;
        while (l < r) {
            if (height[l] <= height[r]) {

                if (height[l] < leftMax) {
                    total += leftMax - height[l];
                } else {
                    leftMax = height[l];
                }
                l++;
            } else {

                if (height[r] < rightMax) {
                    total += rightMax - height[r];
                } else {
                    rightMax = height[r];
                }
                r--;
            }
        }

        return total;
    }


    public int trap2(int[] height) {

        int n = height.length;
        int totalWater = 0;

        int leftMax = 0;
        int rightMax = 0;

        int start = 0;
        int end = n - 1;

        while (start < end) {

            leftMax = Math.max(leftMax, height[start]);
            rightMax = Math.max(rightMax, height[end]);

            if (leftMax < rightMax) {

                totalWater += leftMax - height[start];
                start++;

            } else {

                totalWater += rightMax - height[end];
                end--;
            }
        }

        return totalWater;
    }

    public static void main(String[] args) {

        Trapping_Rain_Water obj = new Trapping_Rain_Water();

        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("Result --> " + obj.trap(height));
    }

}
