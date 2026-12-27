class Solution {
    public boolean isBalanced(String num) {

        int even = 0;
        int odd = 0;

        for(int i = 0; i < num.length(); i++) {

            int digit = num.charAt(i) - '0';

            if(i % 2 == 0) {
                even += digit;
            }
            else {
                odd += digit;
            }
        }

        return even == odd;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna