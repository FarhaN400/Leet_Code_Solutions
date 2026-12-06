class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> map = new HashMap<>();
        Map<Integer, Integer> freq = new HashMap<>();

        for (int[] p : pairs) {
            int a = p[0];
            int b = p[1];

            map.computeIfAbsent(a, k -> new Stack<>()).push(b);

            freq.put(a, freq.getOrDefault(a, 0) + 1);
            freq.put(b, freq.getOrDefault(b, 0) - 1);
        }

        int start = pairs[0][0];

        // Find the starting element
        for (int key : freq.keySet()) {
            if (freq.get(key) == 1) {
                start = key;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        List<Integer> list = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {
            int curr = st.peek();

            if (map.containsKey(curr) &&
                !map.get(curr).isEmpty()) {

                st.push(map.get(curr).pop());

            } else {
                list.add(st.pop());
            }
        }

        Collections.reverse(list);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = list.get(i);
            ans[i][1] = list.get(i + 1);
        }

        return ans;
    }
}