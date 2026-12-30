
import java.util.*;

class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < list1.length; i++) {
            map.put(list1[i], i);
        }

        List<String> ans = new ArrayList<>();
        int minSum = Integer.MAX_VALUE;

        for (int j = 0; j < list2.length; j++) {
            String restaurant = list2[j];

            if (map.containsKey(restaurant)) {
                int sum = map.get(restaurant) + j;

                if (sum < minSum) {
                    minSum = sum;
                    ans.clear();
                    ans.add(restaurant);
                } else if (sum == minSum) {
                    ans.add(restaurant);
                }
            }
        }

        return ans.toArray(new String[0]);
    }
}
