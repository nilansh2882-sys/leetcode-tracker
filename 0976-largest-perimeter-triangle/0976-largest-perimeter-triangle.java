class Solution {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        for(int n=nums.length-1;n>=2;n--){
            if(nums[n-2]+nums[n-1] > nums[n]){
                return nums[n-2]+nums[n-1]+nums[n];
            }
        }
        return 0;
    }
}