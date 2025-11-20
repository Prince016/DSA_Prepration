package BitManipulation;

public class PowerOfTwo {

    public static boolean isPowerOfTwo(int n) {

        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
//          Input: n = 16
//          Output: true
//          Explanation: 24 = 16

        int n = 16;
        System.out.println("Result --> " + isPowerOfTwo(n));
    }
}
