package patterns;

public class Pattern17 {

//          A
//        A B A
//       A B C B A
//     A B C D C B A
//   A B C D E D C B A

    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            char ch = 'A';
            for (int j = 1; j <= (2 * i - 1); j++) {

                System.out.print(ch + " ");
                if (j <= (2 * i - 1) / 2) {
                    ch = (char) (ch + 1);
                } else {
                    ch = (char) (ch - 1);
                }

            }

            System.out.println();
        }
    }

}
