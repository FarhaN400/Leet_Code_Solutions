class Solution {
    public int[] sortItems(int n, int m, int[] group,
                          List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[m];

        // Build both graphs
        for (int v = 0; v < n; v++) {
            for (int u : beforeItems.get(v)) {

                itemGraph.get(u).add(v);
                itemDegree[v]++;

                if (group[u] != group[v]) {
                    groupGraph.get(group[u]).add(group[v]);
                    groupDegree[group[v]]++;
                }
            }
        }

        // Topological sorting
        List<Integer> itemOrder = topo(itemGraph, itemDegree);
        List<Integer> groupOrder = topo(groupGraph, groupDegree);

        // Check for cycles
        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        // Store sorted items according to their groups
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // Generate final answer
        int[] ans = new int[n];
        int idx = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[idx++] = item;
            }
        }

        return ans;
    }

    // Kahn's Algorithm
    public List<Integer> topo(List<List<Integer>> graph,
                              int[] degree) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < degree.length; i++) {
            if (degree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                degree[next]--;

                if (degree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return order;
    }
}