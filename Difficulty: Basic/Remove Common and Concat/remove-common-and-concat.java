class Solution {
    public static String concatenatedString(String s1, String s2) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s1.length(); i++) {
            if (s2.indexOf(s1.charAt(i)) == -1) {
                sb.append(s1.charAt(i));
            }
        }
        for (int i = 0; i < s2.length(); i++) {
            if (s1.indexOf(s2.charAt(i)) == -1) {
                sb.append(s2.charAt(i));
            }
        }
        return sb.length() == 0 ? "-1" : sb.toString();
    }
}