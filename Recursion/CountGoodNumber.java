package Recursion;

public class CountGoodNumber {

    public static final long modulus = 1000000007;

    public static int countGoodNumbers(long n) {
        long ans = 0, even = 0, odd = 0;
        if (n % 2 == 0) {
            even = n / 2;
            odd = n / 2;
        } else {
            even = (n / 2) + 1;
            odd = n / 2;
        }
        return (int) (power(5, even) * power(4, odd) % modulus);
    }

    public static long power(long base, long exponent) {

        if (exponent == 0) return 1;
        long ans = power(base, exponent / 2) % modulus;

        if (exponent % 2 == 0) return (ans * ans) % modulus;
        else return (base * ans * ans) % modulus;
    }

    public static void main(String[] args) {

        long n = 4;
        System.out.println("Result --> " + countGoodNumbers(n));
    }
}
