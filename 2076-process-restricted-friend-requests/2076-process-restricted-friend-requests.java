class Solution {
    public boolean[] friendRequests(int n, int[][] rest, int[][] req) {
        int m = req.length;
        boolean[] ans = new boolean[m];

        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = req[i][0];
            int v = req[i][1];

            if (!directly(u, v, rest)) {
                if (!indirectly(u, v, rest, list)) {
                    ans[i] = true;

                    list.get(u).add(v);
                    list.get(v).add(u);
                } else {
                    ans[i] = false;
                }
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    // Your original directly() function
    public boolean directly(int i, int j, int[][] rest) {
        for (int z = 0; z < rest.length; z++) {
            if ((rest[z][0] == i && rest[z][1] == j) ||
                (rest[z][0] == j && rest[z][1] == i)) {
                return true;
            }
        }
        return false;
    }

    // Corrected indirectly() function
    public boolean indirectly(int i, int j, int[][] rest,
                              List<List<Integer>> list) {

        boolean[] group1 = bfs(i, list);
        boolean[] group2 = bfs(j, list);

        for (int[] r : rest) {
            int u = r[0];
            int v = r[1];

            if ((group1[u] && group2[v]) ||
                (group1[v] && group2[u])) {
                return true;
            }
        }

        return false;
    }

    // Find all direct and indirect friends
    public boolean[] bfs(int start, List<List<Integer>> list) {
        boolean[] visited = new boolean[list.size()];
        Queue<Integer> q = new LinkedList<>();

        q.offer(start);
        visited[start] = true;

        while (!q.isEmpty()) {
            int curr = q.poll();

            for (int friend : list.get(curr)) {
                if (!visited[friend]) {
                    visited[friend] = true;
                    q.offer(friend);
                }
            }
        }

        return visited;
    }
}