package BitManipulation;

public class IthBitSetOrNot {

    public static boolean checkIthBit(int n, int i) {
        return (n & (1 << i)) != 0;
    }

    public static void main(String[] args) {

        int num = 13;  // Binary: 101
        int bitIndex = 1;  // Check the 2nd bit (0-based index)

        if (checkIthBit(num, bitIndex)) {
            System.out.println("The " + bitIndex + "-th bit of " + num + " is set (1).");
        } else {
            System.out.println("The " + bitIndex + "-th bit of " + num + " is not set (0).");
        }
    }
}
