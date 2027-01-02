class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sMax = -1;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch < '0' || ch > '9') continue;

            int digit = ch - '0';

            if(digit > max) {
                sMax = max;
                max = digit;
            }
            else if(digit > sMax && digit < max) {
                sMax = digit;
            }
        }

        return sMax;
    }
}