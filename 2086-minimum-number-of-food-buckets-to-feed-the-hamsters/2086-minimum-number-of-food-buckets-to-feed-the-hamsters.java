class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ch = hamsters.toCharArray();
        int n = ch.length;
        int cnt = 0;
        for(int i = 0 ; i < n ; i++){
            if(ch[i] == 'H'){
                if(i > 0 && ch[i-1] == 'B') continue;
                if(i+1 < n && ch[i+1] == '.'){
                    ch[i+1] = 'B';
                    cnt++;
                }else if(i > 0 && ch[i-1] == '.'){
                    ch[i-1] = 'B';
                    cnt++;
                }else{
                    return -1;
                }
            }
        }
        return cnt;
    }
}