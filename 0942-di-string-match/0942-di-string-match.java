class Solution {
    public int[] diStringMatch(String s) {

        int n = s.length();

        int ans[] = new int[n + 1];

        int left = 0;
        int right = n;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == 'I') {
                ans[i] = left;
                left++;
            } 
            else {
                ans[i] = right;
                right--;
            }
        }

        ans[n] = left;

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna