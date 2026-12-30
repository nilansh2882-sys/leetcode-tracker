
class Solution {
    public String mergeAlternately(String word1, String word2) {

        StringBuilder ans = new StringBuilder();

        int len = Math.min(word1.length(), word2.length());

        for (int i = 0; i < len; i++) {
            ans.append(word1.charAt(i));
            ans.append(word2.charAt(i));
        }

        ans.append(word1.substring(len));
        ans.append(word2.substring(len));

        return ans.toString();
    }
}
