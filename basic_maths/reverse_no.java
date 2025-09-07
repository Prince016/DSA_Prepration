package basic_maths;

class A {

    public static int reverse(int x) {
        int n;
        int res = 0;
        while (x > 0) {
            n = x % 10;
            x = x / 10;
            res = res * 10 + n;
        }
        System.out.println(res);
        return res;
    }

    public static void main(String[] args) {
        int x = 7789;
        reverse(x);
    }
}