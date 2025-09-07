package basic_maths;

class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0)
            return false;

        int n = x;
        int m;
        int res = 0;
        while (n > 0) {
            m = n % 10;
            n = n / 10;
            res = res * 10 + m;
        }

        return x == res;
    }

}
