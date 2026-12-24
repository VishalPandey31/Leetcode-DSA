class Solution {
    public String oddString(String[] words) {

        int n = words.length;
        int m = words[0].length();

        for(int i = 0; i < n; i++) {

            int count = 0;

            for(int j = 0; j < n; j++) {

                boolean same = true;

                for(int k = 0; k < m - 1; k++) {

                    int a = words[i].charAt(k + 1) - words[i].charAt(k);

                    int b = words[j].charAt(k + 1) - words[j].charAt(k);

                    if(a != b) {
                        same = false;
                        break;
                    }
                }

                if(same) {
                    count++;
                }
            }

            if(count == 1) {
                return words[i];
            }
        }

        return "";
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna