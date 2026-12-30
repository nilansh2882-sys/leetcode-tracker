class Solution {
    public int[] fairCandySwap(int[] a, int[] b) {
        int sumA = 0 ;
        HashSet<Integer> set = new HashSet<>();
        int sumB = 0;
        for(int num:b){
            sumB+=num;
        }
        for(int num : a){
            set.add(num);
            sumA+=num;
        }
        int diff = (sumA-sumB)/2;
        for(int num:b){
            int target = num+diff;
            if(set.contains(target)) {
                return new int[]{target,num};
            }
        }
        return new int[]{};
    }
}