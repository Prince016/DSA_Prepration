package BinarySearch.Medium;

public class Square_Root {

    // --------- Brute force
    // --------- Time Complexity: O(N),
    // --------   Space Complexity: O(1),
    public int floorSqrt_BF(int n) {

        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (i * i <= n) {
                ans = i;
            } else {
                break;
            }

        }
        return ans;
    }

    // --------- optimal force
    // --------- Time Complexity: O(N),
    // --------   Space Complexity: O(1),
    int floorSqrt(int n) {

        return -1;
    }

    public static void main(String[] args) {
        Square_Root obj = new Square_Root();

        System.out.println("Result -> " + obj.floorSqrt_BF(4));
        System.out.println("Result -> " + obj.floorSqrt(4));
    }
}
