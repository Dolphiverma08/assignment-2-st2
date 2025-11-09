import java.util.*;

public class PairWithGivenSum {

    static void findPair(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];
            if (map.containsKey(diff)) {
                System.out.println("Pair found: (" + arr[i] + ", " + diff + ")");
                return;
            }
            map.put(arr[i], i);
        }
        System.out.println("No pair found.");
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 2, 5, 3, 1};
        findPair(arr, 10);
    }
}
