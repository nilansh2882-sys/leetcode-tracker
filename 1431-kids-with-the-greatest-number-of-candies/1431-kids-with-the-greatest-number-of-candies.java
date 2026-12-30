class Solution {
    public List<Boolean> kidsWithCandies(int[] c , int ec) {
        List<Boolean> result = new ArrayList<>();
        int max = c[0];
        for(int i:c){
            max = Math.max(max,i);
        }
        for(int i:c){
            if(i+ec>=max){
                result.add(true);
            }else{
                result.add(false);
            }
        }        
        return result;
    }
}