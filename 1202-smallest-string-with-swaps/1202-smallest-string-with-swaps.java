class Solution {
    int[] parent;
    int[] rank;

    public String smallestStringWithSwaps(
            String s, List<List<Integer>> pairs) {

        int n = s.length();
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect the indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group characters by their parent
        Map<Integer, PriorityQueue<Character>> map
                = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.computeIfAbsent(root,
                k -> new PriorityQueue<>())
                .offer(s.charAt(i));
        }

        // Construct the smallest string
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public void union(int a, int b) {
        int p1 = find(a);
        int p2 = find(b);

        if (p1 == p2) return;

        if (rank[p1] < rank[p2]) {
            parent[p1] = p2;
        } else if (rank[p1] > rank[p2]) {
            parent[p2] = p1;
        } else {
            parent[p2] = p1;
            rank[p1]++;
        }
    }
}