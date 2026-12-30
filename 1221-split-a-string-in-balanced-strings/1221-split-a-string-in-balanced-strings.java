
class Solution {
    public int balancedStringSplit(String s) {
        int countL = 0;
        int countR = 0;
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == 'L') {
                countL++;
            } else {
                countR++;
            }

            if (countL == countR) {
                result++;
                countL = 0;
                countR = 0;
            }
        }

        return result;
    }
}
