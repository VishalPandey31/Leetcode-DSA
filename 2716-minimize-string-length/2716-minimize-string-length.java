class Solution {
    public int minimizedStringLength(String s) {
        
           char[] arr = s.toCharArray();

    HashSet <Character> str=new HashSet<>();
    for(int i=0;i<arr.length;i++){
   str.add(arr[i]);

    }
    return str.size();
    }
}