import java.util.*;

class Solution {
    public int minimumPushes(String word) {

        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : word.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int ans = 0;
        int index = 0;

        // Assign highest frequencies the lowest push costs
        for (int i = 25; i >= 0; i--) {

            if (freq[i] == 0) {
                break;
            }

            ans += freq[i] * (index / 8 + 1);
            index++;
        }

        return ans;
    }
}