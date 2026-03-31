package Heaps;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;

public class Replace_Elements_by_Their_Rank {

    public int[] replaceWithRank(int[] arr) {

        int n = arr.length;
        int[] copy_arr = arr.clone();
        Arrays.sort(copy_arr);
        HashMap<Integer, Integer> map = new HashMap<>();

        int rank = 1;
        for (int num : copy_arr) {
            if (!map.containsKey(num)) {
                map.put(num, rank);
                rank++;
            }
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = map.get(arr[i]);
        }
        return result;
    }


    public static void main(String[] args) {
        Replace_Elements_by_Their_Rank obj = new Replace_Elements_by_Their_Rank();

        int[] arr = {1, 5, 8, 15, 8, 25, 9};

        int[] res = obj.replaceWithRank(arr);

        for (int x : res) {
            System.out.print(x + " ");
        }
    }
}
