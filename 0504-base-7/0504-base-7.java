
class Solution {
    public String convertToBase7(int num) {
        if (num == 0) {
            return "0";
        }

        boolean negative = num < 0;
        num = Math.abs(num);

        StringBuilder s = new StringBuilder();

        while (num > 0) {
            int rem = num % 7;
            s.append(rem);
            num /= 7;
        }

        if (negative) {
            s.append('-');
        }

        return s.reverse().toString();
    }
}
