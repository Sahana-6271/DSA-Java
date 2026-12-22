import java.util.*;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long maxSum = 0;

        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right];

            map.put(nums[right],
                    map.getOrDefault(nums[right], 0) + 1);

            // Maintain window size k
            if (right - left + 1 > k) {

                int val = nums[left];

                sum -= val;

                map.put(val, map.get(val) - 1);

                if (map.get(val) == 0) {
                    map.remove(val);
                }

                left++;
            }

            // Check distinct elements
            if (right - left + 1 == k && map.size() == k) {

                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}
