package Stack_And_Queue.MonotonicStackAndQueues;

import DP.Climbing_Stairs;

import java.util.ArrayList;
import java.util.List;

public class Asteroid_Collision {

    public int[] asteroidCollision(int[] asteroids) {

        int n = asteroids.length;

        List<Integer> lst = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (asteroids[i] > 0) lst.add(asteroids[i]);
            else {
                while (!lst.isEmpty() && lst.get(lst.size() - 1) > 0 && lst.getLast() < Math.abs(asteroids[i])) {
                    lst.removeLast();
                }

                if (!lst.isEmpty() && Math.abs(asteroids[i]) == lst.getLast()) {
                    lst.removeLast();
                } else if (lst.isEmpty() || lst.getLast() < 0) {
                    lst.add(asteroids[i]);
                }
            }
        }

        int[] ans = new int[lst.size()];
        for (int i = 0; i < lst.size(); i++) {
            ans[i] = lst.get(i);
        }
        return ans;
    }

    public static void main(String[] args) {

        Asteroid_Collision obj = new Asteroid_Collision();

        int[] arr = {3, 5, -6, 2, -1, 4};
        int[] result = obj.asteroidCollision(arr);
        System.out.print("[");
        for (int val : result) {
            System.out.print(val + " ");
        }
        System.out.println("]");
    }
}
