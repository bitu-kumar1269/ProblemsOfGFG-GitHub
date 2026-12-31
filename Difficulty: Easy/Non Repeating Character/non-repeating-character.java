class Solution {
    public char nonRepeatingChar(String s) {
        // code here
        int n = s.length();
        // for(int i=0; i<n; i++){
        //     boolean found = false;
        //     for(int j=0; j<n; j++){
        //         if(i !=j && s.charAt(i) == s.charAt(j)){
        //             found = true;
        //             break;
        //         }
        //     }
        //     if(!found){
        //         return s.charAt(i);
        //     }
        // }
        // return '$';
        
        // second way to solve
        Map<Character, Integer> map = new LinkedHashMap<>();
        
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        
        for(Map.Entry<Character, Integer> entry: map.entrySet()){
            if(entry.getValue() == 1){
                return entry.getKey();
            }
        }
        return '$';
    }
}
