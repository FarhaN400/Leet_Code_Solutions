class Solution {
    public String resultingString(String s) {
        int j = 0;
        StringBuilder sb = new StringBuilder();
        while(j < s.length()){
            int n = sb.length();
            if(sb.length() == 0){
                sb.append(s.charAt(j));
                j++;
            }else if(Math.abs((s.charAt(j)) - (sb.charAt(n - 1))) == 1 ||
                        Math.abs((s.charAt(j)) - (sb.charAt(n - 1))) == 25){
                    sb.deleteCharAt(n - 1);
                    j++;
            }else{
                sb.append(s.charAt(j));
                j++;
            }
        }
        return sb.toString();
    }
}