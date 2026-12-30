class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] ans = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        if(month < 3){
            month+=12;
            year -= 1;
        }
        int c = year/100;
        int y = year % 100;
        int w = (c/4 - 2*c+y+y/4+13*(month+1)/5+day-1)%7;
        w = (w+7)%7;
        return ans[w];
    }
}