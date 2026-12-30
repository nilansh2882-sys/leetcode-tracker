class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";

        int m = num1.length(), n = num2.length();
        int[] arr = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int p1 = i + j, p2 = i + j + 1;
                int total = mul + arr[p2];
                arr[p2] = total % 10;
                arr[p1] += total / 10;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int digit : arr) {
            if (sb.length() > 0 || digit != 0) {
                sb.append(digit);
            }
        }
        return sb.toString();
    }
}   