
class Solution {
    public String reformat(String s) {

        StringBuilder letters = new StringBuilder();
        StringBuilder digits = new StringBuilder();

        for(int i = 0; i < s.length(); i++){

            char ch = s.charAt(i);

            if(Character.isDigit(ch)){
                digits.append(ch);
            }
            else{
                letters.append(ch);
            }
        }

        if(Math.abs(letters.length() - digits.length()) > 1){
            return "";
        }

        StringBuilder ans = new StringBuilder();

        int i = 0;
        int j = 0;

        boolean letterFirst = letters.length() >= digits.length();

        while(i < letters.length() || j < digits.length()){

            if(letterFirst && i < letters.length()){
                ans.append(letters.charAt(i));
                i++;
            }
            else if(!letterFirst && j < digits.length()){
                ans.append(digits.charAt(j));
                j++;
            }

            letterFirst = !letterFirst;
        }

        return ans.toString();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna