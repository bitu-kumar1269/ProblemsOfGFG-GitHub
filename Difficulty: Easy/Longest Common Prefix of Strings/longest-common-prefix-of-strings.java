class Solution {
    public String longestCommonPrefix(String arr[]) {
        // code here
        String s = arr[0];
        
        for(int i=1; i<arr.length; i++){
            while(arr[i].indexOf(s) != 0){
                s = s.substring(0, s.length()-1);
            }
        }
        return s;
    }
}