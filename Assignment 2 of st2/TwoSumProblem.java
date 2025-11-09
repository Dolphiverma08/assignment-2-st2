import java.util.*;

public class TwoSumProblem {

    static void findTwoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (map.containsKey(diff)) {
                System.out.println("Indices: [" + map.get(diff) + ", " + i + "]");
                return;
            }
            map.put(nums[i], i);
        }
        System.out.println("No two sum found.");
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        findTwoSum(nums, 9);
    }
}

