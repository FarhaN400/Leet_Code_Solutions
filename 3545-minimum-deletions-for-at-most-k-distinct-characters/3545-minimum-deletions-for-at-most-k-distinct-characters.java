class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            map.put(s.charAt(i),
                map.getOrDefault(s.charAt(i), 0) + 1);
        }

        if(map.size() <= k) return 0;

        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int count = 0;

        for(int i = 0; i < map.size() - k; i++){
            count += list.get(i);
        }

        return count;
    }
}