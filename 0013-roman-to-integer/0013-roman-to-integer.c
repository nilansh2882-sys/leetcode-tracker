int value(char s){
    if(s == 'I') return 1;
    if(s == 'V') return 5;
    if(s == 'X') return 10;
    if(s == 'L') return 50;
    if(s == 'C') return 100;
    if(s == 'D') return 500;
    if(s == 'M') return 1000;
    return 0;
}

int romanToInt(char* s) {
    int res = 0;
    int len = strlen(s);
    for(int i = 0;i < len;i++){
        int curr = value(s[i]);
        int next = value(s[i+1]);
        if(curr<next){
            res-=value(s[i]);
        }
        if(curr>=next){
            res+=curr;
        }
    }
    return res;
    
}