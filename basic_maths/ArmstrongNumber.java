package basic_maths;

public class ArmstrongNumber {

    public static boolean IsArmstrongNumber(int n) {

        int original = n;
        int l = (int) Math.log10(n) + 1;
        int res = 0, last;

        while (n > 0) {
            last = n % 10;
            res = res + (int) Math.pow(last, l);
            n = n / 10;

        }
        System.out.println("Ans -> " + (res == original) + res);
        return res == original;

    }

    public static void main(String[] args) {

        int n = 153;
        IsArmstrongNumber(n);
    }
}
