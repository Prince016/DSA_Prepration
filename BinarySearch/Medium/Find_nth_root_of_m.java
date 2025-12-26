package BinarySearch.Medium;

class Solution {

    //------------ Brute Force --------
    public int nthRoot_BF(int n, int m) {
        for (int i = 1; i <= m; i++) {
            long power = (long) Math.pow(i, n);
            if (power == m) return i;
            if (power > m) break;
        }
        return -1;
    }

//    --------------Optimal solution -----------

    public int nthRoot(int n, int m) {
        if (m == 0) return 0;
        int low = 1, high = m;
        while (low <= high) {
            int mid = (low + high) / 2;
            long ans = 1;
            for (int i = 0; i < n; i++) {
                ans *= mid;
                if (ans > m) break;
            }
            if (ans == m) return mid;
            if (ans < m) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        System.out.println("Result -> " + obj.nthRoot(6, 0));
    }
}
