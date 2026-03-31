package Greedy_Algorithm.Easy;

public class Lemonade_Change {


    public boolean lemonadeChange(int[] bills) {
        int n = bills.length;
        int five = 0, ten = 0;

        for (int i = 0; i < n; i++) {
            if (bills[i] == 5) {
                five = five + 1;
            } else if (bills[i] == 10) {
                if (five >= 1) {
                    five -= 1;
                    ten += 1;
                } else return false;
            } else {
                if (ten >= 1 && five >= 1) {
                    five -= 1;
                    ten -= 1;
                } else if (five >= 3) {
                    five -= 3;
                } else return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        Lemonade_Change obj = new Lemonade_Change();
        int[] bills = {5, 5, 5, 10, 20};

        System.out.println("Result --> " + obj.lemonadeChange(bills));

    }
}
