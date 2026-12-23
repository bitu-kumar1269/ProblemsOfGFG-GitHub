class Solution {
    public char maxOccurringChar(String s) {
        // code here
        int[] freq = new int[26];
        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i)-'a']++;
        }
        int max =0; int index = 0;
        for(int i=0; i<freq.length; i++){
            if(freq[i] > max){
                max =  freq[i];
                index = i;
            }
        }
        return (char) (index + 'a');
    }
    
}