class Solution {
    public static boolean checkPangram(String s) {
        int mask = 0;
        int full = (1 << 26) - 1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int idx = -1;
            if (ch >= 'a' && ch <= 'z') {
                idx = ch - 'a';
            } else if (ch >= 'A' && ch <= 'Z') {
                idx = ch - 'A';
            }
            if (idx != -1) {
                mask |= (1 << idx);
                if (mask == full) return true;
            }
        }
        return false;
    }
}