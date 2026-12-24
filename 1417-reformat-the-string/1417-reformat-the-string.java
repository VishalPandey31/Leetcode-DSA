class Solution {
    public String reformat(String s) {
        
        StringBuilder digit =new StringBuilder();
        StringBuilder letter=new StringBuilder();

        for(int i=0;i<s.length();i++){
          
          char ch=s.charAt(i);

          if(ch>='0' && ch<='9'){
            digit.append(ch);
          }else{
            letter.append(ch);
          }
        }

     if(Math.abs(digit.length()-letter.length())>1){
        return "";
     }

     StringBuilder ans=new StringBuilder();

     int i=0;
     int j=0;

     if(digit.length()>letter.length()){
           
           while(i<digit.length() && j<letter.length()){
                ans.append(digit.charAt(i++));
                ans.append(letter.charAt(j++));
           }
           ans.append(digit.charAt(i));
     }else{

        while(i<digit.length() && j<letter.length()){
            ans.append(letter.charAt(j++));
                ans.append(digit.charAt(i++));
                
        }
         if(j < letter.length()) {
                ans.append(letter.charAt(j));
            }
     }
     return ans.toString();

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna