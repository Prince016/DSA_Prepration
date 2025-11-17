package Recursion;

public class PowCalculator {

//    public static double myPow(double x, int n) {
//
//        double sol = Math.pow(x, n);
//        return sol;
//    }

    public static double myPow(double x, int n) {
        double res = 1.0;
        long pow = n;
        if (pow < 0) pow = -1 * pow;
        while (pow > 0) {
            if (pow % 2 == 0) {
                x = x * x;
                pow = pow / 2;
            } else {
                res = res * x;
                pow = pow - 1;
            }
        }
        if (n < 0) res = (double) 1.0 / res;

        return res;
    }

    public static void main(String[] args) {

        double x = 2.00000;
        int n = -2;
        System.out.println("Result -> " + myPow(x, n));
    }
}
