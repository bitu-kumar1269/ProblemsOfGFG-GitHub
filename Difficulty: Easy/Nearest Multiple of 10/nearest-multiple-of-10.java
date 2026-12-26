class Solution {
    public String roundToNearest(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int last = arr[n - 1] - '0';

        arr[n - 1] = '0';
        if (last <= 5) {
            return new String(arr);
        }

        int carry = 1;
        for (int i = n - 2; i >= 0 && carry > 0; i--) {
            int sum = (arr[i] - '0') + carry;
            arr[i] = (char) ((sum % 10) + '0');
            carry = sum / 10;
        }

        if (carry > 0) {
            return "1" + new String(arr);
        }
        return new String(arr);
    }
}