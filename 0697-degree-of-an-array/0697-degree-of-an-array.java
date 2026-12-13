
import java.util.*;

class Solution {
    public int findShortestSubArray(int[] nums) {

        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> first = new HashMap<>();

        int maxFreq = 0;
        int ans = nums.length;

        for(int i = 0; i < nums.length; i++) {

            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);

            first.putIfAbsent(nums[i], i);

            int count = freq.get(nums[i]);

            if(count > maxFreq) {
                maxFreq = count;
                ans = i - first.get(nums[i]) + 1;
            }
            else if(count == maxFreq) {
                ans = Math.min(ans, i - first.get(nums[i]) + 1);
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna