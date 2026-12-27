class Solution {
    public String multiplyStrings(String s1, String s2) {
        int sign = 1;
        int i = 0, j = 0;

        if (s1.charAt(0) == '-') {
            sign *= -1;
            i++;
        }
        if (s2.charAt(0) == '-') {
            sign *= -1;
            j++;
        }

        while (i < s1.length() && s1.charAt(i) == '0') i++;
        while (j < s2.length() && s2.charAt(j) == '0') j++;

        String a = s1.substring(i);
        String b = s2.substring(j);

        if (a.isEmpty() || b.isEmpty()) return "0";

        int n = a.length(), m = b.length();
        int[] res = new int[n + m];

        for (int x = n - 1; x >= 0; x--) {
            int da = a.charAt(x) - '0';
            for (int y = m - 1; y >= 0; y--) {
                int db = b.charAt(y) - '0';
                int sum = res[x + y + 1] + da * db;
                res[x + y + 1] = sum % 10;
                res[x + y] += sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();
        int idx = 0;
        while (idx < res.length && res[idx] == 0) idx++;

        if (idx == res.length) return "0";
        if (sign == -1) sb.append('-');

        while (idx < res.length) {
            sb.append(res[idx++]);
        }
        return sb.toString();
    }
}