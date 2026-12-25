class Solution {
    public String removeSpaces(String s) {
        // code here
        String str = "";
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == ' '){
                continue;
            }
            str += s.charAt(i);
        }
        return str;
    }
}