
class Solution {
    public String getPermutation(int n, int k) {

        List<Integer> nums = new ArrayList<>();
        int fact = 1;

        // Store numbers and calculate (n-1)!
        for (int i = 1; i < n; i++) {
            fact *= i;
            nums.add(i);
        }

        nums.add(n);

        // Convert k to 0-based indexing
        k--;

        StringBuilder ans = new StringBuilder();

        while (true) {

            int index = k / fact;

            ans.append(nums.get(index));
            nums.remove(index);

            if (nums.isEmpty()) {
                break;
            }

            k %= fact;
            fact /= nums.size();
        }

        return ans.toString();
    }
}
