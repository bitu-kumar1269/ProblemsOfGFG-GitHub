class Solution {
    public String longest(String[] arr) {
        // code here
        String res ="";
        int max = 0;
        for(int i=0; i<arr.length; i++){
            int count = 0;
            for(char c: arr[i].toCharArray()){
                count++;
                
            }
            if(count > max){
                max = count;
                res = arr[i];
            }
        }
        return res;
    }
    
}