class Solution {
    public long appealSum(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        long curr = 0;
        long ans = 0;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            curr += i - map.getOrDefault(ch, -1);

            ans += curr;

            map.put(ch, i);
        }

        return ans;
    }
}