
class Solution {
    public String gcdOfStrings(String str1, String str2) {

        // Check whether both strings share a repeating pattern
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        // Find GCD of both string lengths
        int gcd = gcd(str1.length(), str2.length());

        // Return the prefix of GCD length
        return str1.substring(0, gcd);
    }

    // Euclidean algorithm
    public int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }
}
