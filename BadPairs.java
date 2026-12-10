import java.util.*;

class Solution {
    public long countBadPairs(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        long goodPairs = 0;
        long n = nums.length;

        for (int i = 0; i < nums.length; i++) {
            int key = i - nums[i];

            goodPairs += map.getOrDefault(key, 0);

            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        long totalPairs = n * (n - 1) / 2;

        return totalPairs - goodPairs;
    }
}